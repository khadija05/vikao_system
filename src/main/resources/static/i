<!DOCTYPE html><html><head><meta name="viewport" content="width=device-width,initial-scale=1">
<title>Vikao vya Familia</title><style>
*{box-sizing:border-box}body{font-family:Arial;background:#eef2f7;margin:0;padding-bottom:85px;color:#172033}
.hero{background:linear-gradient(135deg,#052e22,#0f766e,#22c55e);color:#fff;padding:45px 20px 70px;text-align:center;border-radius:0 0 38px 38px}
.hero .logo{font-size:65px}.hero h1{font-size:38px;margin:8px 0}.hero p{font-size:18px;opacity:.92;line-height:1.5}
.wrap{max-width:850px;margin:-42px auto 0;padding:0 13px}
.card{background:#fff;padding:22px;border-radius:26px;box-shadow:0 12px 35px #0002;margin-bottom:15px}
input,select{width:100%;padding:15px;margin:6px 0;border:1px solid #dbe2ea;border-radius:15px;font-size:16px;background:#f8fafc}
button{width:100%;padding:15px;margin:6px 0;border:0;border-radius:15px;background:#0f766e;color:#fff;font-weight:bold;font-size:16px;cursor:pointer}
.green{background:#16a34a}.red{background:#dc2626}.white{background:#fff;color:#0f766e}.ghost{background:#e2e8f0;color:#334155}
.features{display:grid;grid-template-columns:1fr 1fr;gap:11px}
.feature{background:#f0fdf4;padding:18px;border-radius:19px;text-align:center}
.feature span{font-size:34px;display:block}
.price{text-align:center;background:linear-gradient(135deg,#fff7ed,#ffedd5);padding:20px;border-radius:20px}
.price b{font-size:30px;color:#ea580c}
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
let user=JSON.parse(localStorage.getItem('user')||'null'),data={members:[],meetings:[],contributions:[],messages:[]},page='home',auth='landing';
const $=id=>document.getElementById(id);
async function api(url,method='GET',body){try{let r=await fetch('https://vikao-system-1.onrender.com/api'+url,{method,headers:{'Content-Type':'application/json','Authorization':'Bearer '+(user?user.token:'')},body:body?JSON.stringify(body):null});return await r.json()}catch(e){return{error:'Backend haijibu, subiri dakika 1 ujaribu tena'}}}
function landing(){$('nav').innerHTML='';$('root').innerHTML=`
<div class="hero"><div class="logo">🏠</div><h1>Vikao vya Familia</h1>
<p>Simamia vikao, michango, madeni na ujumbe wa familia yako sehemu moja, kwa urahisi kabisa.</p>
<button class="white" onclick="auth='login';landing()">🔐 Ingia</button>
<button class="green" onclick="auth='register';landing()">✨ Sajili Familia - Siku 14 Bure</button></div>
<div class="wrap">
${auth=='login'?`<div class="card"><h2>🔐 Ingia</h2>
<input id="phone" placeholder="Namba ya simu"><input id="password" type="password" placeholder="Password">
<button onclick="login()">Ingia Sasa</button>
<button class="ghost" onclick="auth='landing';landing()">⬅ Rudi Page ya Mbele</button>
<p style="text-align:center">Huna akaunti? <a href="#" onclick="auth='register';landing();return false">Sajili familia</a></p></div>`:''}
${auth=='register'?`<div class="card"><h2>✨ Sajili Familia Yako</h2>
<input id="familyName" placeholder="Jina la familia"><input id="name" placeholder="Jina lako">
<input id="phone" placeholder="Namba ya simu"><input id="password" type="password" placeholder="Password">
<button class="green" onclick="register()">Sajili - Anza Siku 14 Bure</button>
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
<p>✅ Vikao<br>✅ Michango<br>✅ Ujumbe</p><button onclick="auth='register';landing()">Chagua Hii</button></div>
<div class="feature" style="background:#dcfce7;border:3px solid #16a34a"><span>⭐</span><b>Familia ya Kati</b><p>Wanachama 11 - 30</p><h3>Tsh 1,000</h3><p>kwa mwanachama / mwezi</p>
<p>✅ Vikao<br>✅ Michango na Madeni<br>✅ WhatsApp kwa Wanachama</p><button class="green" onclick="auth='register';landing()">Chagua Hii</button></div>
<div class="feature"><span>👑</span><b>Familia Kubwa</b><p>Wanachama 31 na zaidi</p><h3>Tsh 1,000</h3><p>kwa mwanachama / mwezi</p>
<p>✅ Huduma Zote<br>✅ Wanachama Wengi<br>✅ Ripoti za Michango</p><button onclick="auth='register';landing()">Chagua Hii</button></div>
<div class="feature" style="background:#fff7ed"><span>🎁</span><b>Jaribio Bure</b><p>Kwa familia mpya</p><h3>BURE</h3><p>Siku 14 za kwanza</p>
<p>✅ Huduma Zote<br>✅ Hakuna Malipo<br>✅ Anza Mara Moja</p><button onclick="auth='register';landing()">Anza Bure</button></div>
</div></div>
<div class="card price"><h3>Bei Rahisi</h3><b>Tsh 1,000</b><p>kwa mwanachama mmoja kwa mwezi<br>Siku 14 za kwanza ni <b>BURE</b></p>
<button onclick="auth='register';landing()">Anza Sasa Bure</button></div>
</div>`}
async function register(){let r=await api('/register-family','POST',{familyName:$('familyName').value,name:$('name').value,phone:$('phone').value,password:$('password').value});
if(r.error)return alert(r.error);alert('Umesajiliwa vizuri');user=r;localStorage.setItem('user',JSON.stringify(r));load()}
async function login(){let r=await api('/login','POST',{phone:$('phone').value,password:$('password').value});
if(r.locked)return $('root').innerHTML='<div class="wrap" style="margin-top:30px"><div class="card"><h1>🔒 Mfumo Umefungwa</h1><p>'+r.message+'</p><button onclick="landing()">Rudi Mbele</button></div></div>';
if(r.error)return alert(r.error);user=r;localStorage.setItem('user',JSON.stringify(r));load()}
async function load(){data=await api('/my-data');if(data.error){alert(data.error);localStorage.clear();user=null;return landing()}show()}
function nav(){let n=[['home','🏠','Nyumbani'],['meetings','📅','Vikao'],['money','💰','Michango'],['members','👥','Wanachama'],['messages','💬','Ujumbe']];
$('nav').innerHTML=n.map(x=>`<button class="${page==x[0]?'active':''}" onclick="page='${x[0]}';show()"><span>${x[1]}</span>${x[2]}</button>`).join('')}
function mName(id){let m=data.members.find(x=>x.id==id);return m?m.name:id}
function boss(){return user.member.role=='CHAIRMAN'||user.member.role=='TREASURER'}
function show(){nav();let debt=data.contributions.reduce((s,c)=>s+c.amount-c.paid,0),paid=data.contributions.reduce((s,c)=>s+c.paid,0);
let myDebt=data.contributions.filter(c=>c.memberId==user.member.id).reduce((s,c)=>s+c.amount-c.paid,0);
let top=`<div class="hero" style="padding:30px 20px 60px;text-align:left"><h1 style="font-size:29px">${user.family.name}</h1>
<p>Karibu ${user.member.name} - Imelipwa mpaka ${user.family.paidUntil}</p></div>
<div class="wrap"><div class="card"><div class="grid">
<div class="stat">👥 Wanachama<b>${data.members.length}</b></div>
<div class="stat">💵 Bei/Mwezi<b>${(data.members.length*1000).toLocaleString()}</b></div>
<div class="stat">🔴 Deni Lako<b class="debt">${myDebt.toLocaleString()}</b></div></div>`;
let end='</div></div>';
if(page=='home')$('root').innerHTML=top+`<h3>Chagua Huduma</h3><div class="menu">
<button onclick="page='meetings';show()">📅<br>Vikao</button><button onclick="page='money';show()">💰<br>Michango</button>
<button onclick="page='members';show()">👥<br>Wanachama</button><button onclick="page='messages';show()">💬<br>Ujumbe</button></div>
<h3>Ujumbe wa Mwisho</h3>${data.messages.slice(0,3).map(m=>`<div class="item">💬 ${m.text}</div>`).join('')||'Hakuna ujumbe'}
<button class="red" onclick="localStorage.clear();location.reload()">Toka</button>`+end;
if(page=='meetings')$('root').innerHTML=top+`<h3>📅 Vikao</h3>
${data.meetings.map(m=>`<div class="item"><b>${m.title}</b><br>📆 ${m.date}<br>📍 ${m.place}<br>${m.minutes||''}</div>`).join('')||'Hakuna kikao'}
${boss()?`<h3>Ongeza Kikao</h3><input id="mt" placeholder="Kichwa"><input id="md" type="date"><input id="mpl" placeholder="Mahali"><input id="mm" placeholder="Maelezo"><button onclick="addMeeting()">Ongeza Kikao</button>`:''}`+end;
if(page=='money')$('root').innerHTML=top+`<h3>💰 Michango</h3><div class="grid">
<div class="stat">Yamekusanywa<b>${paid.toLocaleString()}</b></div><div class="stat">Deni Lote<b class="debt">${debt.toLocaleString()}</b></div>
<div class="stat">Michango<b>${data.contributions.length}</b></div></div>
${data.contributions.map(c=>`<div class="item"><b>${mName(c.memberId)}</b> - ${c.month}<br>Amelipa ${c.paid.toLocaleString()} / ${c.amount.toLocaleString()}<br>Deni <b class="debt">${(c.amount-c.paid).toLocaleString()}</b></div>`).join('')||'Hakuna mchango'}
${boss()?`<h3>Andika Mchango</h3><select id="cm">${data.members.map(m=>`<option value="${m.id}">${m.name}</option>`).join('')}</select>
<input id="cmo" placeholder="Mwezi mfano Januari 2026"><input id="ca" type="number" placeholder="Anatakiwa kulipa">
<input id="cp" type="number" placeholder="Amelipa"><button onclick="addContrib()">Hifadhi Mchango</button>`:''}`+end;
if(page=='members')$('root').innerHTML=top+`<h3>👥 Wanachama</h3>
${data.members.map(m=>`<div class="item"><b>${m.name}</b> <span class="badge">${m.role}</span><br>📱 ${m.phone}
<a class="wa" href="https://wa.me/${m.phone}?text=Habari%20kumbuka%20kikao%20na%20mchango">Mtumie WhatsApp</a></div>`).join('')}
${boss()?`<h3>Ongeza Mwanachama</h3><input id="mn" placeholder="Jina lake"><input id="mp" placeholder="Simu mfano 255712345678">
<input id="mpw" placeholder="Password yake"><button onclick="addMember()">Ongeza Mwanachama</button>`:''}`+end;
if(page=='messages')$('root').innerHTML=top+`<h3>💬 Ujumbe Muhimu</h3>
${data.messages.map(m=>`<div class="item">💬 ${m.text}</div>`).join('')||'Hakuna ujumbe'}`+end;}
async function addMember(){let r=await api('/members','POST',{name:$('mn').value,phone:$('mp').value,password:$('mpw').value});if(r.error)return alert(r.error);alert('Ameongezwa');load()}
async function addMeeting(){let r=await api('/meetings','POST',{title:$('mt').value,date:$('md').value,place:$('mpl').value,minutes:$('mm').value});if(r.error)return alert(r.error);alert('Kikao kimeongezwa');load()}
async function addContrib(){let r=await api('/contributions','POST',{memberId:+$('cm').value,month:$('cmo').value,amount:+$('ca').value,paid:+$('cp').value});if(r.error)return alert(r.error);alert('Mchango umehifadhiwa');load()}
user?load():landing();
</script></body></html>
