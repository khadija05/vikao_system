package com.vikao.controller;
import com.vikao.model.*;import com.vikao.repository.*;
import org.springframework.web.bind.annotation.*;import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import javax.crypto.Mac;import javax.crypto.spec.SecretKeySpec;
import java.time.LocalDate;import java.util.*;
@RestController @RequestMapping("/api") @CrossOrigin("*")
public class ApiController{
final FamilyRepo families;final MemberRepo members;final MeetingRepo meetings;
final ContributionRepo contribs;final MessageRepo messages;final PaymentRepo payments;
final BCryptPasswordEncoder encoder=new BCryptPasswordEncoder();
@Value("${app.secret}") String secret;@Value("${app.owner-key}") String ownerKey;
public ApiController(FamilyRepo f,MemberRepo m,MeetingRepo mt,ContributionRepo c,MessageRepo msg,PaymentRepo p){
families=f;members=m;meetings=mt;contribs=c;messages=msg;payments=p;}
String sign(String d){try{Mac mac=Mac.getInstance("HmacSHA256");
mac.init(new SecretKeySpec(secret.getBytes(),"HmacSHA256"));
return Base64.getUrlEncoder().withoutPadding().encodeToString(mac.doFinal(d.getBytes()));
}catch(Exception e){throw new RuntimeException(e);}}
String token(Member m){String d=m.id+"."+m.familyId+"."+m.role;return d+"."+sign(d);}
Member auth(String h){if(h==null||!h.startsWith("Bearer "))throw new RuntimeException("Login kwanza");
String[] p=h.substring(7).split("\\.");
if(p.length!=4||!sign(p[0]+"."+p[1]+"."+p[2]).equals(p[3]))throw new RuntimeException("Token sio sahihi");
Member m=members.findById(Long.parseLong(p[0])).orElseThrow();
Family f=families.findById(m.familyId).orElseThrow();
if(!f.isActive())throw new RuntimeException("Muda umeisha au umesimamishwa, lipeni kuendelea");return m;}
void boss(Member m){if(!m.role.equals("CHAIRMAN")&&!m.role.equals("TREASURER"))
throw new RuntimeException("Mwenyekiti au Mweka Hazina tu");}
void owner(String k){if(!ownerKey.equals(k))throw new RuntimeException("Owner key sio sahihi");}
@PostMapping("/register-family") public Object register(@RequestBody Map<String,String> b){
if(b.get("password")==null||b.get("password").length()<4)return Map.of("error","Password iwe 4 au zaidi");
if(members.findByPhone(b.get("phone"))!=null)return Map.of("error","Namba imeshasajiliwa");
Family fam=new Family();fam.name=b.get("familyName");
fam.type=b.get("type");fam.people=Integer.parseInt(b.getOrDefault("people","1"));
families.save(fam);
Member m=new Member();m.name=b.get("name");m.phone=b.get("phone");
m.password=encoder.encode(b.get("password"));m.role="CHAIRMAN";m.familyId=fam.id;members.save(m);
String t=token(m);m.password=null;return Map.of("family",fam,"member",m,"token",t);}
@PostMapping("/login") public Object login(@RequestBody Map<String,String> b){
Member m=members.findByPhone(b.get("phone"));
if(m==null||!encoder.matches(b.get("password"),m.password))return Map.of("error","Namba au password sio sahihi");
Family f=families.findById(m.familyId).orElse(null);
if(f!=null&&!f.isActive())return Map.of("locked",true,"message","Muda umeisha. Lipeni Tsh 1,000 kwa mwanachama kuendelea.");
String t=token(m);m.password=null;return Map.of("member",m,"family",f,"token",t);}
@GetMapping("/my-data") public Object myData(@RequestHeader("Authorization") String h){
Member me=auth(h);Long id=me.familyId;List<Member> ms=members.findByFamilyId(id);
ms.forEach(x->x.password=null);
return Map.of("members",ms,"meetings",meetings.findByFamilyId(id),
"contributions",contribs.findByFamilyId(id),"messages",messages.findByFamilyIdOrderByIdDesc(id));}
@PostMapping("/members") public Object addMember(@RequestHeader("Authorization") String h,@RequestBody Member m){
Member me=auth(h);boss(me);
if(members.findByPhone(m.phone)!=null)return Map.of("error","Namba imeshasajiliwa");
m.familyId=me.familyId;m.role="MEMBER";m.password=encoder.encode(m.password);
members.save(m);m.password=null;return m;}
@PostMapping("/meetings") public Meeting addMeeting(@RequestHeader("Authorization") String h,@RequestBody Meeting m){
Member me=auth(h);boss(me);m.familyId=me.familyId;meetings.save(m);
Message x=new Message();x.familyId=m.familyId;
x.text="Kikao: "+m.title+" tarehe "+m.date+" mahali "+m.place;messages.save(x);return m;}
@PostMapping("/contributions") public Contribution addContrib(@RequestHeader("Authorization") String h,@RequestBody Contribution c){
Member me=auth(h);boss(me);c.familyId=me.familyId;contribs.save(c);
Member who=members.findById(c.memberId).orElseThrow();
Message x=new Message();x.familyId=c.familyId;x.memberId=c.memberId;
x.text=who.name+" mchango "+c.month+": amelipa "+c.paid+"/"+c.amount+" deni "+(c.amount-c.paid);
messages.save(x);return c;}
@PutMapping("/contributions/{id}") public Contribution editContrib(
@RequestHeader("Authorization") String h,@PathVariable Long id,@RequestBody Contribution c){
Member me=auth(h);boss(me);
Contribution old=contribs.findById(id).orElseThrow();
if(!old.familyId.equals(me.familyId))throw new RuntimeException("Sio mchango wenu");
old.month=c.month;old.amount=c.amount;old.paid=c.paid;contribs.save(old);
Member who=members.findById(old.memberId).orElseThrow();
Message x=new Message();x.familyId=old.familyId;x.memberId=old.memberId;
x.text=who.name+" mchango umerekebishwa "+old.month+": amelipa "+old.paid+"/"+old.amount+" deni "+(old.amount-old.paid);
messages.save(x);return old;}
@DeleteMapping("/contributions/{id}") public Object delContrib(
@RequestHeader("Authorization") String h,@PathVariable Long id){
Member me=auth(h);boss(me);
Contribution old=contribs.findById(id).orElseThrow();
if(!old.familyId.equals(me.familyId))throw new RuntimeException("Sio mchango wenu");
contribs.deleteById(id);return Map.of("message","Mchango umefutwa");}
@GetMapping("/owner/dashboard") public Object dashboard(@RequestHeader("X-Owner-Key") String k){
owner(k);List<Map<String,Object>> list=new ArrayList<>();long totalMembers=0,monthly=0,active=0;
for(Family f:families.findAll()){long count=members.countByFamilyId(f.id);
totalMembers+=count;monthly+=f.people*1000L;if(f.isActive())active++;
Map<String,Object> x=new HashMap<>();x.put("id",f.id);x.put("name",f.name);
x.put("type",f.type);x.put("people",f.people);x.put("totalPerMonth",f.people*1000);
x.put("paidUntil",f.paidUntil);x.put("suspended",f.suspended);x.put("active",f.isActive());
x.put("members",count);x.put("pricePerMonth",f.people*1000);list.add(x);}
long revenue=payments.findAll().stream().mapToLong(p->p.amount).sum();
return Map.of("families",list,"totalFamilies",list.size(),"activeFamilies",active,
"totalMembers",totalMembers,"expectedPerMonth",monthly,"totalRevenue",revenue,
"payments",payments.findAllByOrderByIdDesc());}
@PostMapping("/owner/family/{id}/pay") public Object pay(@RequestHeader("X-Owner-Key") String k,@PathVariable Long id){
owner(k);Family f=families.findById(id).orElseThrow();
f.paidUntil=(f.isActive()?f.paidUntil:LocalDate.now()).plusMonths(1);f.suspended=false;families.save(f);
Payment p=new Payment();p.familyId=f.id;p.familyName=f.name;p.members=f.people;p.amount=f.people*1000;
payments.save(p);return f;}
@PostMapping("/owner/family/{id}/suspend") public Object suspend(@RequestHeader("X-Owner-Key") String k,@PathVariable Long id){
owner(k);Family f=families.findById(id).orElseThrow();f.suspended=!f.suspended;return families.save(f);}
@DeleteMapping("/owner/family/{id}") public Object delete(@RequestHeader("X-Owner-Key") String k,@PathVariable Long id){
owner(k);families.deleteById(id);return Map.of("message","Familia imefutwa");}
@ExceptionHandler(RuntimeException.class) public Map<String,String> err(RuntimeException e){
return Map.of("error",e.getMessage());}}
