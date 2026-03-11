import React from 'react';
export default function BlogList({ items }){
  if(!items.length) return <p>No blogs found.</p>;
  return (
    <div style={{marginTop:16}}>
      {items.map(b => (
        <div key={b.id} style={{border:'1px solid #ddd', borderRadius:8, padding:12, marginBottom:10}}>
          <h3 style={{margin:'4px 0'}}>{b.blogName}</h3>
          <div style={{color:'#666'}}>{b.category} • {new Date(b.createdAt).toLocaleString()}</div>
          <p style={{marginTop:8}}>{b.articlePreview}</p>
          <div style={{marginTop:8, fontSize:14}}>
            <strong>Author:</strong> {b.author?.username} ({b.author?.email})
          </div>
        </div>
      ))}
    </div>
  );
}
