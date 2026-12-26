package com.vikao.controller;
import com.vikao.model.*;
import com.vikao.repository.*;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDate;
import java.util.*;
@RestController
@RequestMapping("/api")
@CrossOrigin("*")
public class ApiController{
final FamilyRepo families;final MemberRepo members;final MeetingRepo meetings;
final ContributionRepo contribs;final MessageRepo messages;final PaymentRepo payments;
public ApiController(FamilyRepo f,MemberRepo m,MeetingRepo mt,ContributionRepo c,MessageRepo msg,PaymentRepo p){
families=f;members=m;meetings=mt;contribs=c;messages=msg;payments=p;}
static final String OWNER_PASSWORD="OWNER123";
String normPhone(String p){
if(p==null)return null;
p=p.replaceAll("[^0-9]","");
if(p.startsWith("255"))p="0"+p.substring(3);
return p;}
@ExceptionHandler(Exception.class)
public Object handleError(Exception e){
e.printStackTrace();Throwable c=e;
while(c.getCause()!=null)c=c.getCause();
return err("Hitilafu: "+c.getMessage());}
Map<String,String> err(String s){return Map.of("error",s);}
boolean boss(Member m){return "CHAIRMAN".equals(m.getRole())||"TREASURER".equals(m.getRole());}
boolean isOwner(Member m){return m!=null&&"OWNER".equals(m.getRole());}
Member auth(String h){
try{String t=h.replace("Bearer ","").trim();
if(t.equals("OWNER:"+OWNER_PASSWORD)){
Member o=new Member();o.setId(0L);o.setFamilyId(0L);
o.setName("Owner");o.setPhone("OWNER");o.setRole("OWNER");return o;}
return members.findById(Long.parseLong(t)).orElse(null);}catch(Exception e){return null;}}
Map<String,Object> session(Member m){
Family f=families.findById(m.getFamilyId()).orElse(null);
Map<String,Object> r=new HashMap<>();
r.put("token",String.valueOf(m.getId()));r.put("member",m);r.put("family",f);return r;}
void msg(Long familyId,String text){
Message x=new Message();x.setFamilyId(familyId);x.setText(text);messages.save(x);}

@GetMapping("/owner/families")
public Object ownerFamilies(@RequestHeader("Authorization") String h){
Member me=auth(h);if(!isOwner(me))return err("Owner tu");
List<Map<String,Object>> out=new ArrayList<>();
for(Family f:families.findAll()){
Map<String,Object> r=new HashMap<>();
r.put("id",f.getId());r.put("name",f.getName());r.put("type",f.getType());
r.put("people",f.getPeople());r.put("paidUntil",String.valueOf(f.getPaidUntil()));
r.put("members",members.findByFamilyId(f.getId()).size());
r.put("locked",f.getPaidUntil()!=null&&f.getPaidUntil().isBefore(LocalDate.now()));
out.add(r);}
return out;}

@PutMapping("/owner/families/{id}/extend")
public Object ownerExtend(@RequestHeader("Authorization") String h,@PathVariable Long id,@RequestBody Map<String,Object> b){
Member me=auth(h);if(!isOwner(me))return err("Owner tu");
Family f=families.findById(id).orElse(null);
if(f==null)return err("Akaunti haipo");
int months=1;
try{months=Integer.parseInt(String.valueOf(b.get("months")));}catch(Exception e){}
LocalDate base=LocalDate.now();
if(f.getPaidUntil()!=null&&f.getPaidUntil().isAfter(base))base=f.getPaidUntil();
f.setPaidUntil(base.plusDays(30L*months));families.save(f);
Payment p=new Payment();p.setFamilyId(f.getId());p.setFamilyName(f.getName());
p.setMembers(f.getPeople()==null?0:f.getPeople());
p.setAmount((f.getPeople()==null?0:f.getPeople())*1000*months);
payments.save(p);
msg(f.getId(),"✅ Malipo yamepokelewa, mfumo umefunguliwa mpaka "+f.getPaidUntil());
return Map.of("message","Imefunguliwa mpaka "+f.getPaidUntil());}

@DeleteMapping("/owner/families/{id}")
public Object ownerDeleteFamily(@RequestHeader("Authorization") String h,@PathVariable Long id){
Member me=auth(h);if(!isOwner(me))return err("Owner tu");
contribs.findByFamilyId(id).forEach(c->contribs.delete(c));
messages.findByFamilyId(id).forEach(x->messages.delete(x));
meetings.findByFamilyId(id).forEach(x->meetings.delete(x));
payments.findByFamilyId(id).forEach(x->payments.delete(x));
members.findByFamilyId(id).forEach(x->members.delete(x));
families.deleteById(id);
return Map.of("message","Akaunti na data zake zimefutwa");}

@DeleteMapping("/owner/all")
public Object ownerDeleteAll(@RequestHeader(value="Authorization",required=false) String h,
@RequestParam(required=false) String key){
Member me=h==null?null:auth(h);
if(!isOwner(me)&&!OWNER_PASSWORD.equals(key))return err("Owner tu");
contribs.deleteAll();messages.deleteAll();meetings.deleteAll();
payments.deleteAll();members.deleteAll();families.deleteAll();
return Map.of("message","Akaunti zote na data zote zimefutwa");}

@PostMapping({"/register-family","/register","/signup"})
public Object register(@RequestBody Map<String,String> b){
String phone=normPhone(b.get("phone"));
if(phone==null||phone.isBlank())return err("Weka namba ya simu");
if(b.get("password")==null||b.get("password").isBlank())return err("Weka password");
if(members.findByPhone(phone)!=null)return err("Namba hii imeshatumika");
Family f=new Family();f.setName(b.get("familyName"));f.setType(b.get("type"));
try{f.setPeople(Integer.parseInt(b.get("people")));}catch(Exception e){f.setPeople(1);}
f.setPaidUntil(LocalDate.now().plusDays(14));f.setSuspended(false);families.save(f);
Member m=new Member();m.setFamilyId(f.getId());m.setName(b.get("name"));
m.setPhone(phone);m.setPassword(b.get("password"));m.setRole("CHAIRMAN");
members.save(m);msg(f.getId(),"Karibu "+f.getName()+", kikao kimesajiliwa.");
return session(m);}

@PostMapping("/login")
public Object login(@RequestBody Map<String,String> b){
if(OWNER_PASSWORD.equals(b.get("password"))||OWNER_PASSWORD.equals(b.get("phone"))){
Member o=new Member();o.setId(0L);o.setFamilyId(0L);
o.setName("Owner");o.setPhone("OWNER");o.setRole("OWNER");
Family f=new Family();f.setId(0L);f.setName("Owner Dashboard");
f.setType("OWNER");f.setPeople(0);
Map<String,Object> r=new HashMap<>();
r.put("token","OWNER:"+OWNER_PASSWORD);r.put("member",o);r.put("family",f);return r;}
Member m=members.findByPhone(normPhone(b.get("phone")));
if(m==null||!m.getPassword().equals(b.get("password")))return err("Simu au password si sahihi");
Family f=families.findById(m.getFamilyId()).orElse(null);
if(f!=null&&f.getPaidUntil()!=null&&f.getPaidUntil().isBefore(LocalDate.now())){
Map<String,Object> r=new HashMap<>();r.put("locked",true);
r.put("message","Muda wenu umeisha. Lipeni Tsh "+((f.getPeople()==null?1:f.getPeople())*1000)+" kuendelea.");
return r;}
return session(m);}

@PostMapping("/forgot-password")
public Object forgot(@RequestBody Map<String,String> b){
Member m=members.findByPhone(normPhone(b.get("phone")));
if(m==null)return err("Namba hii haipo kwenye mfumo");
msg(m.getFamilyId(),"🔑 "+m.getName()+" ("+m.getPhone()+") amesahau password, mwenyekiti amuwekee mpya kwenye Wanachama > Edit.");
return Map.of("message","Ombi limetumwa kwa mwenyekiti wenu, atakupa password mpya");}

@GetMapping("/my-data")
public Object myData(@RequestHeader("Authorization") String h){
Member me=auth(h);if(me==null)return err("Ingia kwanza");
Map<String,Object> r=new HashMap<>();
r.put("members",members.findByFamilyId(me.getFamilyId()));
r.put("meetings",meetings.findByFamilyId(me.getFamilyId()));
r.put("contributions",contribs.findByFamilyId(me.getFamilyId()));
List<Message> ms=messages.findByFamilyId(me.getFamilyId());
Collections.reverse(ms);r.put("messages",ms);return r;}

@PostMapping("/members")
public Object addMember(@RequestHeader("Authorization") String h,@RequestBody Map<String,String> b){
Member me=auth(h);if(me==null)return err("Ingia kwanza");
if(!boss(me))return err("Huna ruhusa");
String phone=normPhone(b.get("phone"));
if(members.findByPhone(phone)!=null)return err("Namba hii imeshatumika");
Member m=new Member();m.setFamilyId(me.getFamilyId());m.setName(b.get("name"));
m.setPhone(phone);m.setPassword(b.get("password"));m.setRole("MEMBER");
members.save(m);return Map.of("message","Mwanachama ameongezwa");}

@PutMapping("/members/{id}")
public Object editMember(@RequestHeader("Authorization") String h,@PathVariable Long id,@RequestBody Map<String,String> b){
Member me=auth(h);if(me==null)return err("Ingia kwanza");
if(!boss(me))return err("Huna ruhusa");
Member m=members.findById(id).orElse(null);
if(m==null||!m.getFamilyId().equals(me.getFamilyId()))return err("Mwanachama hayupo");
if(b.get("name")!=null&&!b.get("name").isBlank())m.setName(b.get("name"));
if(b.get("phone")!=null&&!b.get("phone").isBlank())m.setPhone(normPhone(b.get("phone")));
if(b.get("password")!=null&&!b.get("password").isBlank())m.setPassword(b.get("password"));
members.save(m);return Map.of("message","Mwanachama amerekebishwa");}

@DeleteMapping("/members/{id}")
public Object delMember(@RequestHeader("Authorization") String h,@PathVariable Long id){
Member me=auth(h);if(me==null)return err("Ingia kwanza");
if(!boss(me))return err("Huna ruhusa");
if(me.getId().equals(id))return err("Huwezi kujifuta mwenyewe");
Member m=members.findById(id).orElse(null);
if(m==null||!m.getFamilyId().equals(me.getFamilyId()))return err("Mwanachama hayupo");
contribs.findByFamilyId(me.getFamilyId()).stream()
.filter(c->c.getMemberId().equals(id)).forEach(c->contribs.delete(c));
members.delete(m);return Map.of("message","Mwanachama na record zake zimefutwa");}

@PostMapping("/meetings")
public Object addMeeting(@RequestHeader("Authorization") String h,@RequestBody Map<String,String> b){
Member me=auth(h);if(me==null)return err("Ingia kwanza");
if(!boss(me))return err("Huna ruhusa");
Meeting mt=new Meeting();mt.setFamilyId(me.getFamilyId());mt.setTitle(b.get("title"));
mt.setDate(b.get("date"));mt.setPlace(b.get("place"));mt.setMinutes(b.get("minutes"));
meetings.save(mt);
msg(me.getFamilyId(),"Kikao: "+mt.getTitle()+" tarehe "+mt.getDate()+" mahali "+mt.getPlace());
return Map.of("message","Kikao kimeongezwa");}

@PutMapping("/meetings/{id}")
public Object editMeeting(@RequestHeader("Authorization") String h,@PathVariable Long id,@RequestBody Map<String,String> b){
Member me=auth(h);if(me==null)return err("Ingia kwanza");
if(!boss(me))return err("Huna ruhusa");
Meeting mt=meetings.findById(id).orElse(null);
if(mt==null||!mt.getFamilyId().equals(me.getFamilyId()))return err("Kikao hakipo");
if(b.get("title")!=null)mt.setTitle(b.get("title"));
if(b.get("date")!=null)mt.setDate(b.get("date"));
if(b.get("place")!=null)mt.setPlace(b.get("place"));
if(b.get("minutes")!=null)mt.setMinutes(b.get("minutes"));
meetings.save(mt);return Map.of("message","Kikao kimerekebishwa");}

@DeleteMapping("/meetings/{id}")
public Object delMeeting(@RequestHeader("Authorization") String h,@PathVariable Long id){
Member me=auth(h);if(me==null)return err("Ingia kwanza");
if(!boss(me))return err("Huna ruhusa");
Meeting mt=meetings.findById(id).orElse(null);
if(mt==null||!mt.getFamilyId().equals(me.getFamilyId()))return err("Kikao hakipo");
meetings.delete(mt);return Map.of("message","Kikao kimefutwa");}

@PostMapping("/contributions")
public Object addContrib(@RequestHeader("Authorization") String h,@RequestBody Map<String,Object> b){
Member me=auth(h);if(me==null)return err("Ingia kwanza");
if(!boss(me))return err("Huna ruhusa");
Long memberId=Long.parseLong(String.valueOf(b.get("memberId")));
String month=String.valueOf(b.get("month"));
String name=b.get("name")==null||String.valueOf(b.get("name")).isBlank()?"Mchango":String.valueOf(b.get("name")).trim();
Contribution c=contribs.findByFamilyIdAndMemberIdAndMonthAndName(me.getFamilyId(),memberId,month,name);
if(c==null){c=new Contribution();c.setFamilyId(me.getFamilyId());c.setMemberId(memberId);c.setMonth(month);c.setName(name);}
c.setAmount(Long.parseLong(String.valueOf(b.get("amount"))));
c.setPaid(Long.parseLong(String.valueOf(b.get("paid"))));
contribs.save(c);return Map.of("message","Mchango umehifadhiwa");}

@PutMapping("/contributions/{id}")
public Object editContrib(@RequestHeader("Authorization") String h,@PathVariable Long id,@RequestBody Map<String,Object> b){
Member me=auth(h);if(me==null)return err("Ingia kwanza");
if(!boss(me))return err("Huna ruhusa");
Contribution c=contribs.findById(id).orElse(null);
if(c==null||!c.getFamilyId().equals(me.getFamilyId()))return err("Mchango haupo");
if(b.get("name")!=null)c.setName(String.valueOf(b.get("name")));
c.setMonth(String.valueOf(b.get("month")));
c.setAmount(Long.parseLong(String.valueOf(b.get("amount"))));
c.setPaid(Long.parseLong(String.valueOf(b.get("paid"))));
contribs.save(c);return Map.of("message","Mchango umerekebishwa");}

@DeleteMapping("/contributions/{id}")
public Object delContrib(@RequestHeader("Authorization") String h,@PathVariable Long id){
Member me=auth(h);if(me==null)return err("Ingia kwanza");
if(!boss(me))return err("Huna ruhusa");
Contribution c=contribs.findById(id).orElse(null);
if(c==null||!c.getFamilyId().equals(me.getFamilyId()))return err("Mchango haupo");
contribs.delete(c);return Map.of("message","Mchango umefutwa");}

@PostMapping("/messages/meeting/{id}")
public Object sendMeeting(@RequestHeader("Authorization") String h,@PathVariable Long id){
Member me=auth(h);if(me==null)return err("Ingia kwanza");
if(!boss(me))return err("Huna ruhusa");
Meeting mt=meetings.findById(id).orElse(null);
if(mt==null||!mt.getFamilyId().equals(me.getFamilyId()))return err("Kikao hakipo");
msg(me.getFamilyId(),"Tangazo la kikao: "+mt.getTitle()+" tarehe "+mt.getDate()+" mahali "+mt.getPlace()+". "+(mt.getMinutes()==null?"":mt.getMinutes()));
return Map.of("message","Ujumbe umetumwa");}

@PostMapping("/messages/debt/{id}")
public Object sendDebt(@RequestHeader("Authorization") String h,@PathVariable Long id){
Member me=auth(h);if(me==null)return err("Ingia kwanza");
if(!boss(me))return err("Huna ruhusa");
Contribution c=contribs.findById(id).orElse(null);
if(c==null||!c.getFamilyId().equals(me.getFamilyId()))return err("Mchango haupo");
Member m=members.findById(c.getMemberId()).orElse(null);
msg(me.getFamilyId(),"Ukumbusho wa deni: "+(m==null?"":m.getName())+" "+(c.getName()==null?"Mchango":c.getName())+" wa "+c.getMonth()+" deni ni "+(c.getAmount()-c.getPaid()));
return Map.of("message","Ujumbe umetumwa");}

@PostMapping("/messages/debts/all")
public Object sendAllDebts(@RequestHeader("Authorization") String h){
Member me=auth(h);if(me==null)return err("Ingia kwanza");
if(!boss(me))return err("Huna ruhusa");
StringBuilder s=new StringBuilder("Madeni: ");
for(Contribution c:contribs.findByFamilyId(me.getFamilyId())){
if(c.getAmount()>c.getPaid()){
Member m=members.findById(c.getMemberId()).orElse(null);
s.append(m==null?"":m.getName()).append(" ")
.append(c.getName()==null?"Mchango":c.getName()).append(" ")
.append(c.getMonth()).append(" deni ").append(c.getAmount()-c.getPaid()).append("; ");}}
msg(me.getFamilyId(),s.toString());
return Map.of("message","Madeni yametumwa");}
}
