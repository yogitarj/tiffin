import React, {useEffect, useState} from 'react';
import axios from 'axios';

export default function Home(){
  const [foods,setFoods] = useState([]);
  useEffect(()=>{
    axios.get((process.env.REACT_APP_API_URL || 'http://localhost:8080') + '/api/foods').then(r=>setFoods(r.data)).catch(e=>console.error(e));
  },[]);

  function addToCart(item){
    const cart = JSON.parse(localStorage.getItem('tiffino_cart')||'[]');
    const found = cart.find(c=>c.foodId===item.id);
    if(found) found.quantity += 1; else cart.push({foodId:item.id, name:item.name, price:item.price, quantity:1, image:item.imageUrl});
    localStorage.setItem('tiffino_cart', JSON.stringify(cart));
    alert('Added to cart');
  }

  return (
    <div>
      <h2>Popular Dishes</h2>
      {foods.map(f=>(
        <div key={f.id} className='card'>
          <img className='food-img' src={f.imageUrl} alt={f.name} />
          <div style={{flex:1}}>
            <h3>{f.name}</h3>
            <p style={{marginTop:6}}>{f.description}</p>
            <div style={{marginTop:8}}>₹{f.price}</div>
          </div>
          <div>
            <button className='button' onClick={()=>addToCart(f)}>Add</button>
          </div>
        </div>
      ))}
    </div>
  );
}
