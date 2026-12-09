// Teste de ponta a ponta da sincronização usando um Firebase simulado (tests/mockfb.js).
// Uso: node tests/sync.test.js   (requer playwright: npm i -D playwright && npx playwright install chromium)
const {chromium}=require('playwright'); const fs=require('fs'); const path=require('path');
const root=path.join(__dirname,'..');
const html=fs.readFileSync(path.join(root,'www/index.html'),'utf8').replace('<script src="vendor/firebase-app-compat.js"></script>','<script src="../tests/mockfb.js"></script>');
const out=path.join(root,'www/_test.html'); fs.writeFileSync(out,html);
(async()=>{ const b=await chromium.launch(); const ctx=await b.newContext({viewport:{width:390,height:844}}); const url='file://'+out; const errs=[];
  const A=await ctx.newPage(); A.on('pageerror',e=>errs.push(e.message));
  await A.goto(url); await A.evaluate(()=>{localStorage.setItem("mockowner","dono@x.com");localStorage.setItem("rp_cloud_cfg",JSON.stringify({apiKey:"a",projectId:"p"}));}); await A.reload(); await A.waitForTimeout(1000);
  await A.fill('#cgEmail','dono@x.com'); await A.fill('#cgPass','123456'); await A.click('#cgCreate'); await A.waitForTimeout(1200);
  await A.click('#newQuote'); await A.waitForTimeout(300); await A.fill('#cl_name','Cliente Teste'); await A.waitForTimeout(1200); await A.click('.back');
  const B=await ctx.newPage(); B.on('pageerror',e=>errs.push(e.message)); await B.goto(url); await B.waitForTimeout(1000);
  await B.fill('#cgEmail','dono@x.com'); await B.fill('#cgPass','123456'); await B.click('#cgEnter'); await B.waitForTimeout(1200);
  const rows=await B.$$eval('#list .row .cl',x=>x.map(e=>e.textContent)); console.log('B vê:',rows);
  console.log(rows.includes('Cliente Teste')?'OK sincronizou':'FALHOU'); console.log('erros:',errs);
  await b.close(); fs.unlinkSync(out); })();
