import React, { useState } from 'react';
import api from './api';
import SearchForm from './components/SearchForm';
import BlogList from './components/BlogList';

export default function App(){
  const [items, setItems] = useState([]);
  const [loading, setLoading] = useState(false);

  const search = async ({ category, from, to }) => {
    try {
      setLoading(true);
      let url = `/blogs/info/${encodeURIComponent(category)}`;
      if (from && to) {
        const fromIso = new Date(from).toISOString();
        const toIso = new Date(to).toISOString();
        url = `/blogs/get/${encodeURIComponent(category)}/${fromIso}/${toIso}`;
      }
      const res = await api.get(url);
      setItems(res.data);
    } catch (e) { alert('Error fetching blogs'); }
    finally { setLoading(false); }
  };

  return (
    <div style={{maxWidth:900, margin:'24px auto', padding:'0 12px'}}>
      <h1>Blog Site</h1>
      <p>Search blogs by category and optional date range.</p>
      <SearchForm onSearch={search} />
      {loading ? <p>Loading…</p> : <BlogList items={items} />}
    </div>
  );
}
