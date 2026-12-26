<!DOCTYPE html><html><head><meta name="viewport" content="width=device-width,initial-scale=1">
<title>Vikao vya Familia</title>
<script src="https://cdnjs.cloudflare.com/ajax/libs/jspdf/2.5.1/jspdf.umd.min.js"></script>
<style>
*{box-sizing:border-box}body{font-family:Arial;background:#eef2f7;margin:0;padding-bottom:85px;color:#172033}
.hero{background:linear-gradient(135deg,#052e22,#0f766e,#22c55e);color:#fff;padding:45px 20px 70px;text-align:center;border-radius:0 0 38px 38px}
.hero .logo{font-size:65px}.hero h1{font-size:38px;margin:8px 0}.hero p{font-size:18px;opacity:.92;line-height:1.5}
.wrap{max-width:850px;margin:-42px auto 0;padding:0 13px}
.card{background:#fff;padding:22px;border-radius:26px;box-shadow:0 12px 35px #0002;margin-bottom:15px}
input,select{width:100%;padding:15px;margin:6px 0;border:1px solid #dbe2ea;border-radius:15px;font-size:16px;background:#f8fafc}
button{width:100%;padding:15px;margin:6px 0;border:0;border-radius:15px;background:#0f766e;color:#fff;font-weight:bold;font-size:16px;cursor:pointer}
button:disabled{opacity:.5}
.green{background:#16a34a}.red{background:#dc2626}.white{background:#fff;color:#0f766e}.ghost{background:#e2e8f0;color:#334155}
.waBtn{background:#25d366}.pdfBtn{background:#dc2626}
.features{display:grid;grid-template-columns:1fr 1fr;gap:11px}
.feature{background:#f0fdf4;padding:18px;border-radius:19px;text-align:center}
.feature span{font-size:34px;display:block}
.price{text-align:center;background:linear-gradient(135deg,#fff7ed,#ffedd5);padding:20px;border-radius:20px}
.price b{font-size:30px;color:#ea580c}
.total{text-align:center;background:#dcfce7;padding:16px;border-radius:16px;margin:8px 0;font-size:17px}
.total b{display:block;font-size:28px;color:#166534}
.grid{display:grid;grid-template-columns:1fr 1fr 1fr;gap:9px}
.stat{background:linear-gradient(135deg,#ecfdf5,#dcfce7);padding:15px 6px;border-radius:18px;text-align:center;font-size:13px}
.stat b{display:block;font-size:19px;margin-top:5px}.debt{color:#dc2626}
.item{background:#f8fafc;border:1px solid #e5eaf1;padding:15px;margin:9px 0;border-radius:17px}
.badge{background:#dcfce7;color:#166534;padding:4px 9px;border-radius:20px;font-size:12px;font-weight:bold}
.wa{background:#25d366;color:#fff;text-decoration:none;display:block;text-align:center;padding:11px;border-radius:12px;font-weight:bold;margin-top:8px}
.nav{position:fixed;bottom:0;left:0;right:0;background:#fff;display:flex;box-shadow:0 -5px 25px #0002;z-index:9}
.nav button{background:none;color:#64748b;border-radius:0;margin:0;padding:11px 2px;font-size:12px}
.nav button.active{color:#0f766e;border-top:4px solid #16a34a}.nav span{display:block;font-size:22px}
.menu{display:grid;grid-template-columns:1fr 1fr;gap:10px}.menu button{height:92px;font-size:17px;background:linear-gradient(135deg,#0f766e,#16a34a)}
.menu button:nth-child(2){background:linear-gradient(135deg,#2563eb,#06b6d4)}
.menu button:nth-child(3){background:linear-gradient(135deg,#9333ea,#ec4899)}
.menu button:nth-child(4){background:linear-gradient(135deg,#ea580c,#f59e0b)}
</style></head><body><div id="root"></div><div class="nav" id="nav"></div>
<script>
let user=null,data={members:[],meetings:[],contributions:[],messages:[]},page='home',auth='landing',busy=false;
const $=id=>document.getElementById(id);
async function api(url,method='GET',body){try{let r=await fetch('/api'+url,{method,headers:{'Content-Type':'application/json','Authorization':'Bearer '+(user?user.token:'')},body:body?JSON.stringify(body):null});return await r.json()}catch(e){return{error:'Backend haijibu, subiri dakika 1 ujaribu tena'}}}
function once(btn){if(busy)return false;busy=true;if(btn){btn.disabled=true;btn.dataset.old=btn.innerText;btn.innerText='⏳ Subiri...'}return true}
function done(){busy=false;document.querySelectorAll('button:disabled').forEach(b=>{b.disabled=false;if(b.dataset.old)b.innerText=b.dataset.old})}
function logout(){user=null;localStorage.removeItem('user');auth='landing';page='home';landing()}
function goRegister(){auth='register';landing();setTimeout(()=>{let f=$('familyName');if(f){f.scrollIntoView({behavior:'smooth',block:'center'});f.focus()}},100)}
function calc(){let n=+$('people').value||0;$('total').innerHTML='Watu '+n+' × Tsh 1,000<b>Tsh '+(n*1000).toLocaleString()+' / mwezi</b>Siku 14 za kwanza BURE'}
function landing(){window.scrollTo(0,0);$('nav').innerHTML='';$('root').innerHTML=`
<div class="hero"><div class="logo">🏠</div><h1>Vikao vya Familia</h1>
<p>Simamia vikao, michango, madeni na ujumbe wa familia yako sehemu moja, kwa urahisi kabisa.</p>
<button class="white" onclick="auth='login';landing()">🔐 Ingia</button>
<button class="green" onclick="goRegister()">✨ Sajili Kikao - Siku 14 Bure</button></div>
<div class="wrap">
${auth=='login'?`<div class="card"><h2>🔐 Ingia</h2>
<input id="phone" placeholder="Namba ya simu"><input id="password" type="password" placeholder="Password">
<button onclick="login(this)">Ingia Sasa</button>
<button class="ghost" onclick="forgot(this)">🔑 Nimesahau Password</button>
<button class="ghost" onclick="auth='landing';landing()">⬅ Rudi Page ya Mbele</button>
<p style="text-align:center">Huna akaunti? <a href="#" onclick="goRegister();return false">Sajili kikao</a></p></div>`:''}
${auth=='register'?`<div class="card"><h2>✨ Sajili Kikao Chako</h2>
<input id="familyName" placeholder="Jina la kikao / familia">
<select id="type"><option value="">-- Chagua Aina ya Kikao --</option>
<option>Familia</option><option>Ukoo</option><option>Marafiki</option>
<option>Kazini</option><option>Dini</option><option>Shule</option><option>Nyingine</option></select>
<input id="people" type="number" min="1" placeholder="Idadi ya watu wenu" oninput="calc()">
<div class="total" id="total">Weka idadi ya watu<b>Tsh 0 / mwezi</b>Siku 14 za kwanza BURE</div>
<input id="name" placeholder="Jina lako">
<input id="phone" placeholder="Namba ya simu"><input id="password" type="password" placeholder="Password">
<button class="green" onclick="register(this)">Sajili - Anza Siku 14 Bure</button>
<button class="ghost" onclick="auth='landing';landing()">⬅ Rudi Page ya Mbele</button>
<p style="text-align:center">Una akaunti? <a href="#" onclick="auth='login';landing();return false">Ingia</a></p></div>`:''}
<div class="card"><h2 style="text-align:center">Huduma Zetu</h2><div class="features">
<div class="feature"><span>📅</span><b>Vikao</b><p>Tangaza kikao, tarehe na mahali</p></div>
<div class="feature"><span>💰</span><b>Michango</b><p>Andika aliyelipa na deni lake</p></div>
<div class="feature"><span>👥</span><b>Wanachama</b><p>Ongeza na watumie WhatsApp</p></div>
<div class="feature"><span>💬</span><b>Ujumbe</b><p>Kila mwanachama aone taarifa</p></div>
</div></div>
<div class="card"><h2 style="text-align:center">📦 Package Zetu</h2><div class="features">
<div class="feature"><span>🌱</span><b>Familia Ndogo</b><p>Wanachama 1 - 10</p><h3>Tsh 1,000</h3><p>kwa mwanachama / mwezi</p>
<p>✅ Vikao<br>✅ Michango<br>✅ Ujumbe</p><button onclick="goRegister()">Chagua Hii</button></div>
<div class="feature" style="background:#dcfce7;border:3px solid #16a34a"><span>⭐</span><b>Familia ya Kati</b><p>Wanachama 11 - 30</p><h3>Tsh 1,000</h3><p>kwa mwanachama / mwezi</p>
<p>✅ Vikao<br>✅ Michango na Madeni<br>✅ WhatsApp kwa Wanachama</p><button class="green" onclick="goRegister()">Chagua Hii</button></div>
<div class="feature"><span>👑</span><b>Familia Kubwa</b><p>Wanachama 31 na zaidi</p><h3>Tsh 1,000</h3><p>kwa mwanachama / mwezi</p>
<p>✅ Huduma Zote<br>✅ Wanachama Wengi<br>✅ Ripoti za Michango</p><button onclick="goRegister()">Chagua Hii</button></div>
<div class="feature" style="background:#fff7ed"><span>🎁</span><b>Jaribio Bure</b><p>Kwa familia mpya</p><h3>BURE</h3><p>Siku 14 za kwanza</p>
<p>✅ Huduma Zote<br>✅ Hakuna Malipo<br>✅ Anza Mara Moja</p><button onclick="goRegister()">Anza Bure</button></div>
</div></div>
<div class="card price"><h3>Bei Rahisi</h3><b>Tsh 1,000</b><p>kwa mwanachama mmoja kwa mwezi<br>Siku 14 za kwanza ni <b>BURE</b></p>
<button onclick="goRegister()">Anza Sasa Bure</button></div>
</div>`}
async function forgot(btn){
let phone=$('phone').value.trim()||prompt('Weka namba yako ya simu');
if(!phone)return;
if(!once(btn))return;
let r=await api('/forgot-password','POST',{phone});done();
alert(r.error||r.message)}
async function register(btn){
if(!$('familyName').value.trim())return alert('Weka jina la kikao');
if(!$('type').value)return alert('Chagua aina ya kikao');
if(!+$('people').value)return alert('Weka idadi ya watu');
if(!$('name').value.trim())return alert('Weka jina lako');
if(!$('phone').value.trim())return alert('Weka namba ya simu');
if($('password').value.length<4)return alert('Password iwe 4 au zaidi');
if(!once(btn))return;
let r=await api('/register-family','POST',{familyName:$('familyName').value,type:$('type').value,people:$('people').value,name:$('name').value,phone:$('phone').value,password:$('password').value});
done();if(r.error)return alert(r.error);alert('Umesajiliwa vizuri');user=r;load()}
async function login(btn){
if(!$('phone').value.trim())return alert('Weka namba ya simu');
if(!$('password').value)return alert('Weka password');
if(!once(btn))return;
let r=await api('/login','POST',{phone:$('phone').value,password:$('password').value});done();
if(r.locked)return $('root').innerHTML='<div class="wrap" style="margin-top:30px"><div class="card"><h1>🔒 Mfumo Umefungwa</h1><p>'+r.message+'</p><button onclick="landing()">Rudi Mbele</button></div></div>';
if(r.error)return alert(r.error);user=r;load()}
async function load(){data=await api('/my-data');if(data.error){alert(data.error);return logout()}show()}
function nav(){let n=[['home','🏠','Nyumbani'],['meetings','📅','Vikao'],['money','💰','Michango'],['members','👥','Wanachama'],['messages','💬','Ujumbe']];
$('nav').innerHTML=n.map(x=>`<button class="${page==x[0]?'active':''}" onclick="page='${x[0]}';show()"><span>${x[1]}</span>${x[2]}</button>`).join('')}
function mName(id){let m=data.members.find(x=>x.id==id);return m?m.name:id}
function mPhone(id){let m=data.members.find(x=>x.id==id);return m?m.phone:''}
function boss(){return user.member.role=='CHAIRMAN'||user.member.role=='TREASURER'}
function waGroup(text){window.open('https://wa.me/?text='+encodeURIComponent(text),'_blank')}
function waPerson(phone,text){window.open('https://wa.me/'+phone+'?text='+encodeURIComponent(text),'_blank')}
function meetingText(m){return '📅 *Tangazo la Kikao - '+user.family.name+'*\n\nKikao: '+m.title+'\nTarehe: '+m.date+'\nMahali: '+m.place+(m.minutes?'\nMaelezo: '+m.minutes:'')+'\n\nTafadhali fika kwa wakati.'}
function debtText(c){return '🔴 *Ukumbusho wa Deni - '+user.family.name+'*\n\nHabari '+mName(c.memberId)+',\nMchango wa '+c.month+' umelipa '+c.paid.toLocaleString()+'/'+c.amount.toLocaleString()+'\nDeni lako ni *'+(c.amount-c.paid).toLocaleString()+'*\n\nTafadhali lipa.'}
function debtsText(){let list=data.contributions.filter(c=>c.amount>c.paid);
if(!list.length)return '✅ *'+user.family.name+'*\nHakuna mwenye deni, wote wamelipa.';
return '🔴 *Madeni - '+user.family.name+'*\n\n'+list.map((c,i)=>(i+1)+'. '+mName(c.memberId)+' - '+c.month+' - Deni '+(c.amount-c.paid).toLocaleString()).join('\n')+'\n\nTafadhali lipeni madeni yenu.'}
function reportText(){let paid=data.contributions.reduce((s,c)=>s+c.paid,0),debt=data.contributions.reduce((s,c)=>s+c.amount-c.paid,0);
return '💰 *Report ya Michango - '+user.family.name+'*\n\n'+data.contributions.map((c,i)=>(i+1)+'. '+mName(c.memberId)+' - '+c.month+'\nAmelipa '+c.paid.toLocaleString()+'/'+c.amount.toLocaleString()+' Deni '+(c.amount-c.paid).toLocaleString()).join('\n\n')+'\n\nJumla imekusanywa: '+paid.toLocaleString()+'\nJumla ya deni: '+debt.toLocaleString()}
async function pdfReport(){
try{
const {jsPDF}=window.jspdf;let doc=new jsPDF();let y=15;
doc.setFontSize(17);doc.text('Report ya Michango',14,y);y+=8;
doc.setFontSize(12);doc.text(user.family.name+' - '+new Date().toLocaleDateString(),14,y);y+=10;
let paid=0,debt=0;
data.contributions.forEach((c,i)=>{paid+=c.paid;debt+=c.amount-c.paid;
if(y>275){doc.addPage();y=15}
doc.text((i+1)+'. '+mName(c.memberId)+' - '+c.month,14,y);y+=6;
doc.text('   Amelipa '+c.paid.toLocaleString()+' / '+c.amount.toLocaleString()+'   Deni '+(c.amount-c.paid).toLocaleString(),14,y);y+=9;});
y+=4;doc.setFontSize(13);
doc.text('Jumla imekusanywa: '+paid.toLocaleString(),14,y);y+=8;
doc.text('Jumla ya deni: '+debt.toLocaleString(),14,y);
let blob=doc.output('blob');
let file=new File([blob],'report-michango.pdf',{type:'application/pdf'});
if(navigator.canShare&&navigator.canShare({files:[file]})){
await navigator.share({files:[file],title:'Report ya Michango',text:reportText()});
}else{doc.save('report-michango.pdf');alert('PDF imepakuliwa, ishea kwenye group la WhatsApp')}
}catch(e){if(e.name!='AbortError')alert('PDF imeshindikana, jaribu tena')}}
function show(){window.scrollTo(0,0);nav();let debt=data.contributions.reduce((s,c)=>s+c.amount-c.paid,0),paid=data.contributions.reduce((s,c)=>s+c.paid,0);
let myDebt=data.contributions.filter(c=>c.memberId==user.member.id).reduce((s,c)=>s+c.amount-c.paid,0);
let top=`<div class="hero" style="padding:30px 20px 60px;text-align:left"><h1 style="font-size:29px">${user.family.name}</h1>
<p>${user.family.type||''} - Watu ${user.family.people||data.members.length}<br>Karibu ${user.member.name} - Imelipwa mpaka ${user.family.paidUntil}</p>
<button class="red" onclick="logout()">🚪 Toka (Logout)</button></div>
<div class="wrap"><div class="card"><div class="grid">
<div class="stat">👥 Wanachama<b>${data.members.length}</b></div>
<div class="stat">💵 Kulipa Mfumo/Mwezi<b>Tsh ${((user.family.people||data.members.length)*1000).toLocaleString()}</b></div>
<div class="stat">🔴 Deni Lako<b class="debt">${myDebt.toLocaleString()}</b></div></div>`;
let end='</div></div>';
if(page=='home')$('root').innerHTML=top+`<h3>Chagua Huduma</h3><div class="menu">
<button onclick="page='meetings';show()">📅<br>Vikao</button><button onclick="page='money';show()">💰<br>Michango</button>
<button onclick="page='members';show()">👥<br>Wanachama</button><button onclick="page='messages';show()">💬<br>Ujumbe</button></div>
<button class="pdfBtn" onclick="pdfReport()">📄 Tengeneza Report PDF - Tuma WhatsApp</button>
<button class="waBtn" onclick="waGroup(reportText())">🟢 Tuma Report Group la WhatsApp</button>
<h3>Ujumbe wa Mwisho</h3>${data.messages.slice(0,3).map(m=>`<div class="item">💬 ${m.text}</div>`).join('')||'Hakuna ujumbe'}`+end;
if(page=='meetings')$('root').innerHTML=top+`<h3>📅 Vikao</h3>
${data.meetings.map(m=>`<div class="item"><b>${m.title}</b><br>📆 ${m.date}<br>📍 ${m.place}<br>${m.minutes||''}
${boss()?`<button class="green" onclick="sendMeeting(${m.id},this)">📩 Tuma Ujumbe Mfumoni</button>
<button class="waBtn" onclick="waGroup(meetingText(data.meetings.find(x=>x.id==${m.id})))">🟢 Tuma Group la WhatsApp</button>
<button onclick="editMeeting(${m.id})">✏️ Edit Kikao</button>
<button class="red" onclick="delMeeting(${m.id},this)">🗑 Futa Kikao</button>`:''}</div>`).join('')||'Hakuna kikao'}
${boss()?`<h3>Ongeza Kikao</h3><input id="mt" placeholder="Kichwa"><input id="md" type="date"><input id="mpl" placeholder="Mahali"><input id="mm" placeholder="Maelezo"><button onclick="addMeeting(this)">Ongeza Kikao</button>`:''}`+end;
if(page=='money')$('root').innerHTML=top+`<h3>💰 Michango</h3>
${boss()?`<button class="green" onclick="sendAllDebts(this)">📩 Tuma Madeni Yote Mfumoni</button>
<button class="waBtn" onclick="waGroup(debtsText())">🟢 Tuma Madeni Group la WhatsApp</button>
<button class="pdfBtn" onclick="pdfReport()">📄 Report PDF - Tuma WhatsApp</button>
<button class="waBtn" onclick="waGroup(reportText())">🟢 Tuma Report Group la WhatsApp</button>`:''}
<div class="grid">
<div class="stat">Yamekusanywa<b>${paid.toLocaleString()}</b></div><div class="stat">Deni Lote<b class="debt">${debt.toLocaleString()}</b></div>
<div class="stat">Michango<b>${data.contributions.length}</b></div></div>
${data.contributions.map(c=>`<div class="item"><b>${mName(c.memberId)}</b> - ${c.month}<br>Amelipa ${c.paid.toLocaleString()} / ${c.amount.toLocaleString()}<br>Deni <b class="debt">${(c.amount-c.paid).toLocaleString()}</b>
${boss()&&c.amount>c.paid?`<button class="green" onclick="sendDebt(${c.id},this)">📩 Tuma Ujumbe Mfumoni</button>
<button class="waBtn" onclick="waPerson('${mPhone(c.memberId)}',debtText(data.contributions.find(x=>x.id==${c.id})))">🟢 Mtumie WhatsApp Yeye Mwenyewe</button>`:''}
${boss()?`<button onclick="editContrib(${c.id})">✏️ Edit Mchango</button>
<button class="red" onclick="delContrib(${c.id},this)">🗑 Futa Mchango</button>`:''}</div>`).join('')||'Hakuna mchango'}
${boss()?`<h3>Andika Mchango</h3><select id="cm">${data.members.map(m=>`<option value="${m.id}">${m.name}</option>`).join('')}</select>
<input id="cmo" placeholder="Mwezi mfano Januari 2026"><input id="ca" type="number" placeholder="Anatakiwa kulipa">
<input id="cp" type="number" placeholder="Amelipa"><button onclick="addContrib(this)">Hifadhi Mchango</button>`:''}`+end;
if(page=='members')$('root').innerHTML=top+`<h3>👥 Wanachama</h3>
${data.members.map(m=>`<div class="item"><b>${m.name}</b> <span class="badge">${m.role}</span><br>📱 ${m.phone}
<a class="wa" href="https://wa.me/${m.phone}?text=${encodeURIComponent('Habari '+m.name+', kumbuka kikao na mchango wa '+user.family.name)}">Mtumie WhatsApp</a>
${boss()&&m.id!=user.member.id?`<button onclick="editMember(${m.id})">✏️ Edit Mwanachama</button>
<button class="red" onclick="delMember(${m.id},this)">🗑 Futa Mwanachama na Record Zake</button>`:''}</div>`).join('')}
${boss()?`<h3>Ongeza Mwanachama</h3><input id="mn" placeholder="Jina lake"><input id="mp" placeholder="Simu mfano 0712345678">
<input id="mpw" placeholder="Password yake"><button onclick="addMember(this)">Ongeza Mwanachama</button>`:''}`+end;
if(page=='messages')$('root').innerHTML=top+`<h3>💬 Ujumbe Muhimu</h3>
${data.messages.map(m=>`<div class="item">💬 ${m.text}
<button class="waBtn" onclick="waGroup(this.parentElement.innerText)">🟢 Tuma Group la WhatsApp</button></div>`).join('')||'Hakuna ujumbe'}`+end;}
async function addMember(btn){
if(!$('mn').value.trim())return alert('Weka jina');
if(!$('mp').value.trim())return alert('Weka simu');
if(data.members.some(m=>m.phone==$('mp').value.trim()))return alert('Mwanachama huyu tayari yupo, simu imeshatumika');
if(!once(btn))return;
let r=await api('/members','POST',{name:$('mn').value,phone:$('mp').value,password:$('mpw').value});done();
if(r.error)return alert(r.error);alert('Ameongezwa');load()}
async function editMember(id){let m=data.members.find(x=>x.id==id);
let n=prompt('Jina',m.name);if(n==null)return;
let p=prompt('Simu',m.phone);if(p==null)return;
let pw=prompt('Password mpya, acha wazi kama hutaki kubadili','');if(pw==null)return;
if(!once())return;
let r=await api('/members/'+id,'PUT',{name:n,phone:p,password:pw});done();
if(r.error)return alert(r.error);alert('Mwanachama amerekebishwa');load()}
async function delMember(id,btn){let m=data.members.find(x=>x.id==id);
if(!confirm('Kumfuta '+m.name+' na michango yake yote?'))return;
if(!once(btn))return;
let r=await api('/members/'+id,'DELETE');done();
if(r.error)return alert(r.error);alert('Amefutwa na record zake');load()}
async function addMeeting(btn){if(!once(btn))return;let r=await api('/meetings','POST',{title:$('mt').value,date:$('md').value,place:$('mpl').value,minutes:$('mm').value});done();if(r.error)return alert(r.error);alert('Kikao kimeongezwa na ujumbe umetumwa');load()}
async function editMeeting(id){let m=data.meetings.find(x=>x.id==id);
let t=prompt('Kichwa',m.title);if(t==null)return;
let d=prompt('Tarehe mfano 2026-01-10',m.date);if(d==null)return;
let p=prompt('Mahali',m.place);if(p==null)return;
let mm=prompt('Maelezo',m.minutes||'');if(mm==null)return;
if(!once())return;
let r=await api('/meetings/'+id,'PUT',{title:t,date:d,place:p,minutes:mm});done();
if(r.error)return alert(r.error);alert('Kikao kimerekebishwa');load()}
async function delMeeting(id,btn){
if(!confirm('Kufuta kikao hiki kabisa?'))return;
if(!once(btn))return;
let r=await api('/meetings/'+id,'DELETE');done();
if(r.error)return alert(r.error);alert('Kikao kimefutwa');load()}
async function addContrib(btn){if(!once(btn))return;let r=await api('/contributions','POST',{memberId:+$('cm').value,month:$('cmo').value,amount:+$('ca').value,paid:+$('cp').value});done();if(r.error)return alert(r.error);alert('Mchango umehifadhiwa');load()}
async function editContrib(id){let c=data.contributions.find(x=>x.id==id);
let m=prompt('Mwezi',c.month);if(m==null)return;
let a=prompt('Anatakiwa kulipa',c.amount);if(a==null)return;
let p=prompt('Amelipa',c.paid);if(p==null)return;
if(!once())return;
let r=await api('/contributions/'+id,'PUT',{month:m,amount:+a,paid:+p});done();
if(r.error)return alert(r.error);alert('Mchango umerekebishwa');load()}
async function delContrib(id,btn){
if(!confirm('Una uhakika kufuta mchango huu?'))return;
if(!once(btn))return;
let r=await api('/contributions/'+id,'DELETE');done();
if(r.error)return alert(r.error);alert('Mchango umefutwa');load()}
async function sendMeeting(id,btn){if(!once(btn))return;let r=await api('/messages/meeting/'+id,'POST');done();alert(r.error||r.message);load()}
async function sendDebt(id,btn){if(!once(btn))return;let r=await api('/messages/debt/'+id,'POST');done();alert(r.error||r.message);load()}
async function sendAllDebts(btn){if(!once(btn))return;let r=await api('/messages/debts/all','POST');done();alert(r.error||r.message);load()}
landing();
</script></body></html>
