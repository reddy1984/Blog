import React, { useState } from 'react';
export default function SearchForm({ onSearch }){
  const [category, setCategory] = useState('');
  const [from, setFrom] = useState('');
  const [to, setTo] = useState('');
  const submit = e => {
    e.preventDefault();
    if(!category.trim()) return alert('Category is required');
    if(from && to && new Date(from) > new Date(to)) return alert('From must be <= To');
    onSearch({ category: category.trim(), from, to });
  };
  return (
    <form onSubmit={submit} style={{display:'flex', gap:12, alignItems:'center', flexWrap:'wrap'}}>
      <input placeholder="Category" value={category} onChange={e=>setCategory(e.target.value)} />
      <label>From: <input type="datetime-local" value={from} onChange={e=>setFrom(e.target.value)} /></label>
      <label>To: <input type="datetime-local" value={to} onChange={e=>setTo(e.target.value)} /></label>
      <button type="submit">Search</button>
    </form>
  );
}
