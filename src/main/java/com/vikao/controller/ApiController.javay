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
static final Map<String,String[]> COUNTRIES=Map.of(
"TZ",new String[]{"255","Tsh","1000","0[67][0-9]{8}"},
"KE",new String[]{"254","Ksh","100","0[17][0-9]{8}"},
"UG",new String[]{"256","UGX","3000","0[37][0-9]{8}"},
"RW",new String[]{"250","RWF","1000","07[2389][0-9]{7}"},
"BI",new String[]{"257","BIF","2000","[67][0-9]{7}"},
"MZ",new String[]{"258","MZN","50","8[234567][0-9]{7}"},
"ZM",new String[]{"260","ZMW","20","09[567][0-9]{7}"});
String countryOf(String c){return c!=null&&COUNTRIES.containsKey(c)?c:"TZ";}
String currency(String c){return COUNTRIES.get(countryOf(c))[1];}
long price(String c){return Long.parseLong(COUNTRIES.get(countryOf(c))[2]);}
int billPeople(Family f){return Math.max(10,f==null||f.getPeople()==null?0:f.getPeople());}
String localPhone(String country,String p){
if(p==null)return null;
p=p.replaceAll("[^0-9]","");
String code=COUNTRIES.get(countryOf(country))[0];
if(p.startsWith(code))p=p.substring(code.length());
if(!p.startsWith("0")&&!countryOf(country).equals("BI")&&!countryOf(country).equals("MZ"))p="0"+p;
return p;}
boolean validPhone(String country,String p){
return p!=null&&localPhone(country,p).matches(COUNTRIES.get(countryOf(country))[3]);}
String intlPhone(String country,String p){
String local=localPhone(country,p);
if(local==null)return null;
if(local.startsWith("0"))local=local.substring(1);
return COUNTRIES.get(countryOf(country))[0]+local;}
Member findPhone(String country,String p){
if(p==null)return null;
Member m=members.findByPhone(intlPhone(country,p));
if(m!=null)return m;
m=members.findByPhone(localPhone(country,p));
if(m!=null)return m;
for(String c:COUNTRIES.keySet()){
m=members.findByPhone(intlPhone(c,p));
if(m!=null)return m;}
return null;}
String familyCountry(Member m){
Family f=families.findById(m.getFamilyId()).orElse(null);
return f==null?"TZ":countryOf(f.getCountry());}
boolean blank(String s){return s==null||s.isBlank();}
String trim(String s){return s==null?"":s.trim();}
@ExceptionHandler(Exception.class)
public Object handleError(Exception e){
e.printStackTrace();Throwable c=e;
while(c.getCause()!=null)c=c.getCause();
return err("Hitilafu: "+c.getMessage());}
Map<String,String> err(String s){return Map.of("error",s);}
boolean boss(Member m){return "CHAIRMAN".equals(m.getRole())||"TREASURER".equals(m.getRole());}
boolean isOwner(Member m){return m!=null&&"OWNER".equals(m.getRole());}
boolean locked(Member m){
if(m==null||isOwner(m))return false;
Family f=families.findById(m.getFamilyId()).orElse(null);
return f==null||f.getPaidUntil()==null||f.getPaidUntil().isBefore(LocalDate.now());}
Map<String,String> lockErr(Member m){
Family f=families.findById(m.getFamilyId()).orElse(null);
String c=f==null?"TZ":f.getCountry();
return err("🔒 Muda wenu umeisha. Lipeni "+currency(c)+" "+(billPeople(f)*price(c))+" kuendelea kutumia mfumo.");}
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
r.put("people",f.getPeople());
r.put("country",countryOf(f.getCountry()));
r.put("currency",currency(f.getCountry()));
r.put("price",price(f.getCountry()));
r.put("amount",billPeople(f)*price(f.getCountry()));
r.put("paidUntil",String.valueOf(f.getPaidUntil()));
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
if(months<1||months>12)return err("Miezi iwe kati ya 1 na 12");
if(b.get("people")!=null){
try{int people=Integer.parseInt(String.valueOf(b.get("people")));
if(people<1||people>500)return err("Idadi ya watu iwe kati ya 1 na 500");
if(Math.max(10,people)<members.findByFamilyId(f.getId()).size())
return err("Idadi haiwezi kuwa chini ya wanachama waliopo "+members.findByFamilyId(f.getId()).size());
f.setPeople(people);}catch(NumberFormatException e){return err("Idadi ya watu si sahihi");}}
LocalDate base=LocalDate.now();
if(f.getPaidUntil()!=null&&f.getPaidUntil().isAfter(base))base=f.getPaidUntil();
f.setPaidUntil(base.plusDays(30L*months));families.save(f);
Payment p=new Payment();p.setFamilyId(f.getId());p.setFamilyName(f.getName());
p.setMembers(billPeople(f));
p.setAmount((int)(billPeople(f)*price(f.getCountry())*months));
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
String country=countryOf(b.get("country"));
if(trim(b.get("familyName")).length()<3)return err("Weka jina la kikao, herufi 3 au zaidi");
if(blank(b.get("type")))return err("Chagua aina ya kikao");
int people;
try{people=Integer.parseInt(trim(b.get("people")));}catch(Exception e){return err("Weka idadi ya watu");}
if(people<1||people>500)return err("Idadi ya watu iwe kati ya 1 na 500");
if(trim(b.get("name")).length()<3)return err("Weka jina lako kamili");
if(!validPhone(country,b.get("phone")))return err("Namba ya simu si sahihi kwa nchi uliyochagua");
if(b.get("password")==null||b.get("password").length()<4)return err("Password iwe 4 au zaidi");
if(findPhone(country,b.get("phone"))!=null)return err("Namba hii imeshatumika");
Family f=new Family();f.setName(trim(b.get("familyName")));f.setType(trim(b.get("type")));
f.setPeople(people);f.setCountry(country);
f.setLanguage(blank(b.get("lang"))?"sw":b.get("lang"));
f.setPaidUntil(LocalDate.now().plusDays(14));f.setSuspended(false);families.save(f);
Member m=new Member();m.setFamilyId(f.getId());m.setName(trim(b.get("name")));
m.setPhone(intlPhone(country,b.get("phone")));m.setPassword(b.get("password"));m.setRole("CHAIRMAN");
members.save(m);msg(f.getId(),"Karibu "+f.getName()+", kikao kimesajiliwa.");
return session(m);}

@PostMapping("/login")
public Object login(@RequestBody Map<String,String> b){
if(OWNER_PASSWORD.equals(b.get("password"))||OWNER_PASSWORD.equals(b.get("phone"))){
Member o=new Member();o.setId(0L);o.setFamilyId(0L);
o.setName("Owner");o.setPhone("OWNER");o.setRole("OWNER");
Family f=new Family();f.setId(0L);f.setName("Owner Dashboard");
f.setType("OWNER");f.setPeople(0);f.setCountry("TZ");
Map<String,Object> r=new HashMap<>();
r.put("token","OWNER:"+OWNER_PASSWORD);r.put("member",o);r.put("family",f);return r;}
if(blank(b.get("password")))return err("Weka password");
Member m=findPhone(countryOf(b.get("country")),b.get("phone"));
if(m==null||!m.getPassword().equals(b.get("password")))return err("Simu au password si sahihi");
if(locked(m)){
Family f=families.findById(m.getFamilyId()).orElse(null);
Map<String,Object> r=new HashMap<>();r.put("locked",true);
r.put("message","Muda wenu umeisha. Lipeni "+currency(f==null?"TZ":f.getCountry())+" "+(billPeople(f)*price(f==null?"TZ":f.getCountry()))+" kuendelea.");
return r;}
return session(m);}

@PostMapping("/forgot-password")
public Object forgot(@RequestBody Map<String,String> b){
Member m=findPhone(countryOf(b.get("country")),b.get("phone"));
if(m==null)return err("Namba hii haipo kwenye mfumo");
if(locked(m))return lockErr(m);
msg(m.getFamilyId(),"🔑 "+m.getName()+" ("+m.getPhone()+") amesahau password, mwenyekiti amuwekee mpya kwenye Wanachama > Edit.");
return Map.of("message","Ombi limetumwa kwa mwenyekiti wenu, atakupa password mpya");}

@GetMapping("/my-data")
public Object myData(@RequestHeader("Authorization") String h){
Member me=auth(h);if(me==null)return err("Ingia kwanza");
if(locked(me))return lockErr(me);
Map<String,Object> r=new HashMap<>();
r.put("members",members.findByFamilyId(me.getFamilyId()));
r.put("meetings",meetings.findByFamilyId(me.getFamilyId()));
r.put("contributions",contribs.findByFamilyId(me.getFamilyId()));
List<Message> ms=messages.findByFamilyId(me.getFamilyId());
Collections.reverse(ms);r.put("messages",ms);return r;}

@PostMapping("/members")
public Object addMember(@RequestHeader("Authorization") String h,@RequestBody Map<String,String> b){
Member me=auth(h);if(me==null)return err("Ingia kwanza");
if(locked(me))return lockErr(me);
if(!boss(me))return err("Huna ruhusa");
Family f=families.findById(me.getFamilyId()).orElse(null);
if(f==null)return err("Kikao hakipo");
int limit=billPeople(f);
int count=members.findByFamilyId(me.getFamilyId()).size();
if(count>=limit)
return err("Wanachama wamejaa "+count+"/"+limit+". Huwezi kuongeza mwingine mpaka uongeze idadi ya malipo.");
if(trim(b.get("name")).length()<3)return err("Weka jina kamili la mwanachama");
String country=familyCountry(me);
if(!validPhone(country,b.get("phone")))return err("Namba ya simu si sahihi kwa nchi yenu");
if(b.get("password")==null||b.get("password").length()<4)return err("Password yake iwe 4 au zaidi");
if(findPhone(country,b.get("phone"))!=null)return err("Namba hii imeshatumika");
Member m=new Member();m.setFamilyId(me.getFamilyId());m.setName(trim(b.get("name")));
m.setPhone(intlPhone(country,b.get("phone")));m.setPassword(b.get("password"));m.setRole("MEMBER");
members.save(m);return Map.of("message","Mwanachama ameongezwa");}

@PutMapping("/members/{id}")
public Object editMember(@RequestHeader("Authorization") String h,@PathVariable Long id,@RequestBody Map<String,String> b){
Member me=auth(h);if(me==null)return err("Ingia kwanza");
if(locked(me))return lockErr(me);
if(!boss(me))return err("Huna ruhusa");
Member m=members.findById(id).orElse(null);
if(m==null||!m.getFamilyId().equals(me.getFamilyId()))return err("Mwanachama hayupo");
if(!blank(b.get("name"))){
if(trim(b.get("name")).length()<3)return err("Jina liwe herufi 3 au zaidi");
m.setName(trim(b.get("name")));}
if(!blank(b.get("phone"))){
String country=familyCountry(me);
if(!validPhone(country,b.get("phone")))return err("Namba ya simu si sahihi kwa nchi yenu");
Member other=findPhone(country,b.get("phone"));
if(other!=null&&!other.getId().equals(id))return err("Namba hii imeshatumika kwa mwanachama mwingine");
m.setPhone(intlPhone(country,b.get("phone")));}
if(!blank(b.get("password"))){
if(b.get("password").length()<4)return err("Password iwe 4 au zaidi");
m.setPassword(b.get("password"));}
members.save(m);return Map.of("message","Mwanachama amerekebishwa");}

@DeleteMapping("/members/{id}")
public Object delMember(@RequestHeader("Authorization") String h,@PathVariable Long id){
Member me=auth(h);if(me==null)return err("Ingia kwanza");
if(locked(me))return lockErr(me);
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
if(locked(me))return lockErr(me);
if(!boss(me))return err("Huna ruhusa");
if(trim(b.get("title")).length()<3)return err("Weka kichwa cha kikao");
if(blank(b.get("date")))return err("Chagua tarehe ya kikao");
try{if(LocalDate.parse(trim(b.get("date"))).isBefore(LocalDate.now()))
return err("Tarehe ya kikao isiwe iliyopita");}
catch(Exception e){return err("Tarehe si sahihi");}
if(trim(b.get("place")).length()<2)return err("Weka mahali pa kikao");
Meeting mt=new Meeting();mt.setFamilyId(me.getFamilyId());mt.setTitle(trim(b.get("title")));
mt.setDate(trim(b.get("date")));mt.setPlace(trim(b.get("place")));mt.setMinutes(trim(b.get("minutes")));
meetings.save(mt);
msg(me.getFamilyId(),"Kikao: "+mt.getTitle()+" tarehe "+mt.getDate()+" mahali "+mt.getPlace());
return Map.of("message","Kikao kimeongezwa");}

@PutMapping("/meetings/{id}")
public Object editMeeting(@RequestHeader("Authorization") String h,@PathVariable Long id,@RequestBody Map<String,String> b){
Member me=auth(h);if(me==null)return err("Ingia kwanza");
if(locked(me))return lockErr(me);
if(!boss(me))return err("Huna ruhusa");
Meeting mt=meetings.findById(id).orElse(null);
if(mt==null||!mt.getFamilyId().equals(me.getFamilyId()))return err("Kikao hakipo");
if(b.get("title")!=null){
if(trim(b.get("title")).length()<3)return err("Kichwa kiwe herufi 3 au zaidi");
mt.setTitle(trim(b.get("title")));}
if(b.get("date")!=null){
try{LocalDate.parse(trim(b.get("date")));}catch(Exception e){return err("Tarehe si sahihi, mfano 2026-12-30");}
mt.setDate(trim(b.get("date")));}
if(b.get("place")!=null){
if(trim(b.get("place")).length()<2)return err("Weka mahali pa kikao");
mt.setPlace(trim(b.get("place")));}
if(b.get("minutes")!=null)mt.setMinutes(trim(b.get("minutes")));
meetings.save(mt);return Map.of("message","Kikao kimerekebishwa");}

@DeleteMapping("/meetings/{id}")
public Object delMeeting(@RequestHeader("Authorization") String h,@PathVariable Long id){
Member me=auth(h);if(me==null)return err("Ingia kwanza");
if(locked(me))return lockErr(me);
if(!boss(me))return err("Huna ruhusa");
Meeting mt=meetings.findById(id).orElse(null);
if(mt==null||!mt.getFamilyId().equals(me.getFamilyId()))return err("Kikao hakipo");
meetings.delete(mt);return Map.of("message","Kikao kimefutwa");}

@PostMapping("/contributions")
public Object addContrib(@RequestHeader("Authorization") String h,@RequestBody Map<String,Object> b){
Member me=auth(h);if(me==null)return err("Ingia kwanza");
if(locked(me))return lockErr(me);
if(!boss(me))return err("Huna ruhusa");
Long memberId,amount,paid;
try{memberId=Long.parseLong(String.valueOf(b.get("memberId")));
amount=Long.parseLong(String.valueOf(b.get("amount")));
paid=b.get("paid")==null?0L:Long.parseLong(String.valueOf(b.get("paid")));}
catch(Exception e){return err("Kiasi si sahihi");}
Member target=members.findById(memberId).orElse(null);
if(target==null||!target.getFamilyId().equals(me.getFamilyId()))return err("Mwanachama hayupo kwenye kikao chenu");
String month=trim(String.valueOf(b.get("month")==null?"":b.get("month")));
String name=b.get("name")==null||String.valueOf(b.get("name")).isBlank()?"Mchango":String.valueOf(b.get("name")).trim();
if(name.length()<2)return err("Weka jina la mchango");
if(month.length()<3)return err("Weka mwezi, mfano Januari 2026");
if(amount<=0)return err("Kiasi anatakiwa kulipa kiwe zaidi ya 0");
if(paid<0)return err("Kiasi alicholipa kisiwe chini ya 0");
if(paid>amount)return err("Amelipa zaidi ya anatakiwa. Angalia kiasi.");
Contribution c=contribs.findByFamilyIdAndMemberIdAndMonthAndName(me.getFamilyId(),memberId,month,name);
if(c==null){c=new Contribution();c.setFamilyId(me.getFamilyId());c.setMemberId(memberId);c.setMonth(month);c.setName(name);}
c.setAmount(amount);c.setPaid(paid);
contribs.save(c);return Map.of("message","Mchango umehifadhiwa");}

@PutMapping("/contributions/{id}")
public Object editContrib(@RequestHeader("Authorization") String h,@PathVariable Long id,@RequestBody Map<String,Object> b){
Member me=auth(h);if(me==null)return err("Ingia kwanza");
if(locked(me))return lockErr(me);
if(!boss(me))return err("Huna ruhusa");
Contribution c=contribs.findById(id).orElse(null);
if(c==null||!c.getFamilyId().equals(me.getFamilyId()))return err("Mchango haupo");
Long amount,paid;
try{amount=Long.parseLong(String.valueOf(b.get("amount")));
paid=Long.parseLong(String.valueOf(b.get("paid")));}
catch(Exception e){return err("Kiasi si sahihi");}
String name=b.get("name")==null?c.getName():String.valueOf(b.get("name")).trim();
String month=trim(String.valueOf(b.get("month")==null?"":b.get("month")));
if(name==null||name.length()<2)return err("Weka jina la mchango");
if(month.length()<3)return err("Weka mwezi sahihi");
if(amount<=0)return err("Kiasi anatakiwa kulipa kiwe zaidi ya 0");
if(paid<0)return err("Kiasi alicholipa kisiwe chini ya 0");
if(paid>amount)return err("Amelipa zaidi ya anatakiwa. Angalia kiasi.");
c.setName(name);c.setMonth(month);c.setAmount(amount);c.setPaid(paid);
contribs.save(c);return Map.of("message","Mchango umerekebishwa");}

@DeleteMapping("/contributions/{id}")
public Object delContrib(@RequestHeader("Authorization") String h,@PathVariable Long id){
Member me=auth(h);if(me==null)return err("Ingia kwanza");
if(locked(me))return lockErr(me);
if(!boss(me))return err("Huna ruhusa");
Contribution c=contribs.findById(id).orElse(null);
if(c==null||!c.getFamilyId().equals(me.getFamilyId()))return err("Mchango haupo");
contribs.delete(c);return Map.of("message","Mchango umefutwa");}

@PostMapping("/messages/meeting/{id}")
public Object sendMeeting(@RequestHeader("Authorization") String h,@PathVariable Long id){
Member me=auth(h);if(me==null)return err("Ingia kwanza");
if(locked(me))return lockErr(me);
if(!boss(me))return err("Huna ruhusa");
Meeting mt=meetings.findById(id).orElse(null);
if(mt==null||!mt.getFamilyId().equals(me.getFamilyId()))return err("Kikao hakipo");
msg(me.getFamilyId(),"Tangazo la kikao: "+mt.getTitle()+" tarehe "+mt.getDate()+" mahali "+mt.getPlace()+". "+(mt.getMinutes()==null?"":mt.getMinutes()));
return Map.of("message","Ujumbe umetumwa");}

@PostMapping("/messages/debt/{id}")
public Object sendDebt(@RequestHeader("Authorization") String h,@PathVariable Long id){
Member me=auth(h);if(me==null)return err("Ingia kwanza");
if(locked(me))return lockErr(me);
if(!boss(me))return err("Huna ruhusa");
Contribution c=contribs.findById(id).orElse(null);
if(c==null||!c.getFamilyId().equals(me.getFamilyId()))return err("Mchango haupo");
Member m=members.findById(c.getMemberId()).orElse(null);
msg(me.getFamilyId(),"Ukumbusho wa deni: "+(m==null?"":m.getName())+" "+(c.getName()==null?"Mchango":c.getName())+" wa "+c.getMonth()+" deni ni "+(c.getAmount()-c.getPaid()));
return Map.of("message","Ujumbe umetumwa");}

@PostMapping("/messages/debts/all")
public Object sendAllDebts(@RequestHeader("Authorization") String h){
Member me=auth(h);if(me==null)return err("Ingia kwanza");
if(locked(me))return lockErr(me);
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
