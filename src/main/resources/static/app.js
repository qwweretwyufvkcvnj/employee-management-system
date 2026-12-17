const $ = id => document.getElementById(id);
const form = $('form'), dialog = $('dialog');
let employees = [], editing = null;
async function api(path='', options={}) {
  const response = await fetch('/api/employees'+path,{...options,headers:{'Content-Type':'application/json',...options.headers}});
  if(response.status===204) return null;
  const data = await response.json().catch(()=>({}));
  if(!response.ok) throw new Error([data.message||'Request failed',...Object.entries(data.fields||{}).map(([k,v])=>k+': '+v)].join('\n'));
  return data;
}
function element(tag, text, cls) { const e=document.createElement(tag); e.textContent=text; if(cls)e.className=cls; return e; }
function render() {
  const query=$('search').value.toLowerCase().trim(), dept=$('department').value;
  const filtered=employees.filter(e=>(!dept||e.department===dept)&&[e.name,e.email,e.jobTitle].join(' ').toLowerCase().includes(query));
  $('rows').replaceChildren();
  for(const e of filtered){
    const tr=document.createElement('tr');
    const person=element('td',e.name); person.append(element('small',e.email)); tr.append(person);
    for(const value of [e.jobTitle,e.department,e.hireDate]) tr.append(element('td',value));
    const status=document.createElement('td'); status.append(element('span',e.status==='ACTIVE'?'Active':'Inactive','badge '+(e.status==='ACTIVE'?'active':''))); tr.append(status);
    const controls=element('td','','actions'), edit=element('button','Edit'), del=element('button','Delete','danger');
    edit.onclick=()=>openForm(e); del.onclick=()=>remove(e); controls.append(edit,del); tr.append(controls); $('rows').append(tr);
  }
  if(!filtered.length){const tr=document.createElement('tr'),td=element('td',employees.length?'No employees match your search.':'No employees yet. Add your first employee.','empty');td.colSpan=6;tr.append(td);$('rows').append(tr);}
  $('count').textContent=filtered.length+' of '+employees.length+' employees';
}
async function load(){
  try {
    employees=await api();
    $('total').textContent=employees.length;
    $('active').textContent=employees.filter(e=>e.status==='ACTIVE').length;
    const depts=[...new Set(employees.map(e=>e.department))].sort();
    $('departments').textContent=depts.length;
    const selected=$('department').value;
    $('department').replaceChildren(new Option('All departments',''),...depts.map(d=>new Option(d,d)));
    if(depts.includes(selected)) $('department').value=selected;
    $('message').textContent=''; render();
  } catch(err){$('message').textContent=err.message+' — check that the Spring Boot server is running.';$('message').className='error';}
}
function openForm(e){
  editing=e?.id??null; form.reset(); $('form-error').textContent='';
  $('form-title').textContent=editing?'Edit employee':'Add employee';
  const now=new Date(); const today=[now.getFullYear(),String(now.getMonth()+1).padStart(2,'0'),String(now.getDate()).padStart(2,'0')].join('-');
  form.elements.hireDate.max=today;
  if(e) for(const key of ['name','email','jobTitle','department','hireDate','status']) form.elements[key].value=e[key];
  else form.elements.hireDate.value=today;
  dialog.showModal();
}
async function remove(e){
  if(!confirm('Delete '+e.name+'? This cannot be undone.'))return;
  try{await api('/'+e.id,{method:'DELETE'});await load();}
  catch(err){$('message').textContent=err.message;$('message').className='error';}
}
form.onsubmit=async event=>{
  event.preventDefault(); $('form-error').textContent=''; $('save').disabled=true;
  try{await api(editing?'/'+editing:'',{method:editing?'PUT':'POST',body:JSON.stringify(Object.fromEntries(new FormData(form)))});dialog.close();await load();}
  catch(err){$('form-error').textContent=err.message;}
  finally{$('save').disabled=false;}
};
$('add').onclick=()=>openForm(); $('close').onclick=$('cancel').onclick=()=>dialog.close();
$('search').oninput=render; $('department').onchange=render; load();
