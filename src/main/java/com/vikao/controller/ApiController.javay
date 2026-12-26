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
String phone(String p){if(p==null)return "";
p=p.replaceAll("[^0-9]","");
if(p.startsWith("0"))p="255"+p.substring(1);
return p;}
boolean validPhone(String p){return p.matches("255[67][0-9]{8}");}
boolean blank(String s){return s==null||s.trim().isEmpty();}
Member auth(String h){if(h==null||!h.startsWith("Bearer "))throw new RuntimeException("Login kwanza");
String[] p=h.substring(7).split("\\.");
if(p.length!=4||!sign(p[0]+"."+p[1]+"."+p[2]).equals(p[3]))throw new RuntimeException("Token sio sahihi");
Member m=members.findById(Long.parseLong(p[0])).orElseThrow();
Family f=families.findById(m.familyId).orElseThrow();
if(!f.isActive())throw new RuntimeException("Muda umeisha au umesimamishwa, lipeni kuendelea");return m;}
void boss(Member m){if(!m.role.equals("CHAIRMAN")&&!m.role.equals("TREASURER"))
throw new RuntimeException("Mwenyekiti au Mweka Hazina tu");}
void owner(String k){if(!ownerKey.equals(k))throw new RuntimeException("Owner key sio sahihi");}
void sendMsg(Long familyId,Long memberId,String text){
Message x=new Message();x.familyId=familyId;x.memberId=memberId;x.text=text;messages.save(x);}
@PostMapping("/register-family") public Object register(@RequestBody Map<String,String> b){
if(blank(b.get("familyName")))return Map.of("error","Weka jina la kikao");
if(blank(b.get("type")))return Map.of("error","Chagua aina ya kikao");
if(blank(b.get("name")))return Map.of("error","Weka jina lako");
int people;try{people=Integer.parseInt(b.get("people"));}catch(Exception e){return Map.of("error","Weka idadi ya watu");}
if(people<1||people>10000)return Map.of("error","Idadi ya watu sio sahihi");
String ph=phone(b.get("phone"));
if(!validPhone(ph))return Map.of("error","Namba ya simu sio sahihi, mfano 0712345678");
if(b.get("password")==null||b.get("password").length()<4)return Map.of("error","Password iwe 4 au zaidi");
if(members.findByPhone(ph)!=null)return Map.of("error","Namba hii imeshasajiliwa, ingia badala ya kusajili tena");
Family fam=new Family();fam.name=b.get("familyName").trim();
fam.type=b.get("type");fam.people=people;families.save(fam);
Member m=new Member();m.name=b.get("name").trim();m.phone=ph;
m.password=encoder.encode(b.get("password"));m.role="CHAIRMAN";m.familyId=fam.id;members.save(m);
String t=token(m);m.password=null;return Map.of("family",fam,"member",m,"token",t);}
@PostMapping("/login") public Object login(@RequestBody Map<String,String> b){
String ph=phone(b.get("phone"));
if(!validPhone(ph))return Map.of("error","Namba ya simu sio sahihi");
if(blank(b.get("password")))return Map.of("error","Weka password");
Member m=members.findByPhone(ph);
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
if(blank(m.name))return Map.of("error","Weka jina la mwanachama");
m.phone=phone(m.phone);
if(!validPhone(m.phone))return Map.of("error","Namba ya simu sio sahihi, mfano 0712345678");
if(m.password==null||m.password.length()<4)return Map.of("error","Password yake iwe 4 au zaidi");
if(members.findByPhone(m.phone)!=null)return Map.of("error","Namba hii imeshasajiliwa, haiwezi kusajiliwa tena");
m.name=m.name.trim();m.familyId=me.familyId;m.role="MEMBER";
m.password=encoder.encode(m.password);members.save(m);m.password=null;return m;}
@PostMapping("/meetings") public Object addMeeting(@RequestHeader("Authorization") String h,@RequestBody Meeting m){
Member me=auth(h);boss(me);
if(blank(m.title))return Map.of("error","Weka kichwa cha kikao");
if(blank(m.date))return Map.of("error","Chagua tarehe ya kikao");
if(blank(m.place))return Map.of("error","Weka mahali pa kikao");
m.familyId=me.familyId;meetings.save(m);
sendMsg(m.familyId,null,"📅 Tangazo la Kikao: "+m.title+" tarehe "+m.date+" mahali "+m.place+(blank(m.minutes)?"":" - "+m.minutes));
return m;}
@PostMapping("/messages/meeting/{id}") public Object sendMeetingMsg(
@RequestHeader("Authorization") String h,@PathVariable Long id){
Member me=auth(h);boss(me);
Meeting m=meetings.findById(id).orElseThrow();
if(!m.familyId.equals(me.familyId))return Map.of("error","Sio kikao chenu");
sendMsg(m.familyId,null,"📅 Ukumbusho wa Kikao: "+m.title+" tarehe "+m.date+" mahali "+m.place+(blank(m.minutes)?"":" - "+m.minutes)+". Tafadhali fika kwa wakati.");
return Map.of("message","Ujumbe wa kikao umetumwa kwa wanachama wote");}
@PostMapping("/messages/debt/{id}") public Object sendDebtMsg(
@RequestHeader("Authorization") String h,@PathVariable Long id){
Member me=auth(h);boss(me);
Contribution c=contribs.findById(id).orElseThrow();
if(!c.familyId.equals(me.familyId))return Map.of("error","Sio mchango wenu");
long debt=c.amount-c.paid;
if(debt<=0)return Map.of("error","Huyu hana deni");
Member who=members.findById(c.memberId).orElseThrow();
sendMsg(c.familyId,c.memberId,"🔴 Ukumbusho wa Deni: "+who.name+", mchango wa "+c.month+" umelipa "+c.paid+"/"+c.amount+", deni lako ni "+debt+". Tafadhali lipa.");
return Map.of("message","Ujumbe wa deni umetumwa kwa "+who.name);}
@PostMapping("/messages/debts/all") public Object sendAllDebts(@RequestHeader("Authorization") String h){
Member me=auth(h);boss(me);int sent=0;
for(Contribution c:contribs.findByFamilyId(me.familyId)){
long debt=c.amount-c.paid;if(debt<=0)continue;
Member who=members.findById(c.memberId).orElse(null);if(who==null)continue;
sendMsg(c.familyId,c.memberId,"🔴 Ukumbusho wa Deni: "+who.name+", mchango wa "+c.month+" umelipa "+c.paid+"/"+c.amount+", deni lako ni "+debt+". Tafadhali lipa.");
sent++;}
return Map.of("message","Ujumbe wa madeni umetumwa kwa watu "+sent);}
@PostMapping("/contributions") public Object addContrib(@RequestHeader("Authorization") String h,@RequestBody Contribution c){
Member me=auth(h);boss(me);
if(c.memberId==null)return Map.of("error","Chagua mwanachama");
if(blank(c.month))return Map.of("error","Weka mwezi wa mchango");
c.month=c.month.trim();
if(c.amount<=0)return Map.of("error","Kiasi anatakiwa kulipa kiwe zaidi ya 0");
if(c.paid<0)return Map.of("error","Kiasi amelipa hakiwezi kuwa chini ya 0");
Member who=members.findById(c.memberId).orElse(null);
if(who==null||!who.familyId.equals(me.familyId))return Map.of("error","Mwanachama sio wa kikao chenu");
Contribution old=contribs.findByFamilyIdAndMemberIdAndMonth(me.familyId,c.memberId,c.month);
if(old!=null){
if(old.paid+c.paid>c.amount)return Map.of("error","Jumla itazidi anatakiwa kulipa, amebakiza deni "+(c.amount-old.paid));
old.amount=c.amount;old.paid=old.paid+c.paid;contribs.save(old);
sendMsg(old.familyId,old.memberId,who.name+" ameongeza mchango "+old.month+": sasa amelipa "+old.paid+"/"+old.amount+" deni "+(old.amount-old.paid));
return old;}
if(c.paid>c.amount)return Map.of("error","Amelipa zaidi ya anatakiwa, hakiki kiasi");
c.familyId=me.familyId;contribs.save(c);
sendMsg(c.familyId,c.memberId,who.name+" mchango "+c.month+": amelipa "+c.paid+"/"+c.amount+" deni "+(c.amount-c.paid));
return c;}
@PutMapping("/contributions/{id}") public Object editContrib(
@RequestHeader("Authorization") String h,@PathVariable Long id,@RequestBody Contribution c){
Member me=auth(h);boss(me);
if(blank(c.month))return Map.of("error","Weka mwezi wa mchango");
if(c.amount<=0)return Map.of("error","Kiasi anatakiwa kulipa kiwe zaidi ya 0");
if(c.paid<0||c.paid>c.amount)return Map.of("error","Kiasi amelipa sio sahihi");
Contribution old=contribs.findById(id).orElseThrow();
if(!old.familyId.equals(me.familyId))return Map.of("error","Sio mchango wenu");
old.month=c.month.trim();old.amount=c.amount;old.paid=c.paid;contribs.save(old);
Member who=members.findById(old.memberId).orElseThrow();
sendMsg(old.familyId,old.memberId,who.name+" mchango umerekebishwa "+old.month+": amelipa "+old.paid+"/"+old.amount+" deni "+(old.amount-old.paid));
return old;}
@DeleteMapping("/contributions/{id}") public Object delContrib(
@RequestHeader("Authorization") String h,@PathVariable Long id){
Member me=auth(h);boss(me);
Contribution old=contribs.findById(id).orElseThrow();
if(!old.familyId.equals(me.familyId))return Map.of("error","Sio mchango wenu");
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
