(function(){
  const LS=localStorage, K="mockfs";
  const load=()=>JSON.parse(LS.getItem(K)||"{}"), save=o=>{ LS.setItem(K,JSON.stringify(o)); fire(); };
  const listeners=new Set();
  function fire(){ listeners.forEach(f=>{ try{f();}catch(e){console.error(e);} }); }
  window.addEventListener("storage",e=>{ if(e.key===K) fire(); });
  let user=JSON.parse(sessionStorage.getItem("mockuser")||"null");
  const authCbs=[];
  const err=(code)=>{ const e=new Error(code); e.code=code; return e; };
  function allowed(path, write){
    if(!user) return false; const em=user.email.toLowerCase(), owner=(LS.getItem("mockowner")||"").toLowerCase();
    const isOwner= em===owner; const member = isOwner || !!load()["members/"+em];
    if(path.startsWith("members/")) return write ? isOwner : member;
    return member;
  }
  const clean=o=>JSON.parse(JSON.stringify(o));
  function docRef(path){ return {
    id:path.split("/").pop(),
    async set(d){ if(!allowed(path,true)) throw err("permission-denied"); const s=load(); s[path]=clean(d); save(s); },
    async delete(){ if(!allowed(path,true)) throw err("permission-denied"); const s=load(); delete s[path]; save(s); },
    async get(){ if(!allowed(path,false)) throw err("permission-denied"); const s=load(); return snapDoc(path, s[path]); },
    onSnapshot(cb, ecb){ const f=()=>{ if(!allowed(path,false)){ ecb&&ecb(err("permission-denied")); return; } cb(snapDoc(path, load()[path])); }; listeners.add(f); setTimeout(f,10); return ()=>listeners.delete(f); }
  }; }
  function snapDoc(path,d){ return {id:path.split("/").pop(), exists: d!==undefined, data:()=>d===undefined?undefined:clean(d)}; }
  function colRef(name){ return {
    doc:id=>docRef(name+"/"+id),
    onSnapshot(cb, ecb){ const f=()=>{ if(!allowed(name+"/x",false)){ ecb&&ecb(err("permission-denied")); return; } const s=load(); const docs=Object.keys(s).filter(k=>k.startsWith(name+"/")&&k.split("/").length===2).map(k=>snapDoc(k,s[k])); cb({docs}); }; listeners.add(f); setTimeout(f,10); return ()=>listeners.delete(f); }
  }; }
  const fs={ settings(){}, async enablePersistence(){}, collection:colRef, doc:docRef };
  const auth={
    get currentUser(){ return user; },
    onAuthStateChanged(cb){ setTimeout(()=>cb(user),5); return ()=>{}; },
    async signInWithEmailAndPassword(e,p){ const u=JSON.parse(LS.getItem("mockauth")||"{}"); if(!u[e]) throw err("auth/invalid-credential"); if(u[e]!==p) throw err("auth/invalid-credential"); user={email:e}; sessionStorage.setItem("mockuser",JSON.stringify(user)); return {user}; },
    async createUserWithEmailAndPassword(e,p){ const u=JSON.parse(LS.getItem("mockauth")||"{}"); if(u[e]) throw err("auth/email-already-in-use"); if(p.length<6) throw err("auth/weak-password"); u[e]=p; LS.setItem("mockauth",JSON.stringify(u)); user={email:e}; sessionStorage.setItem("mockuser",JSON.stringify(user)); return {user}; },
    async signOut(){ user=null; sessionStorage.removeItem("mockuser"); },
    async sendPasswordResetEmail(){}
  };
  window.firebase={ apps:[], initializeApp(c){ this.apps.push(c); return {}; }, auth:()=>auth, firestore:()=>fs };
})();
