import React, {useEffect, useState} from 'react';
import axios from 'axios';
import { useNavigate } from 'react-router-dom';

export default function Cart(){
  const [cart,setCart] = useState([]);
  const nav = useNavigate();
  useEffect(()=> setCart(JSON.parse(localStorage.getItem('tiffino_cart')||'[]')), []);

  function remove(idx){
    const c = [...cart]; c.splice(idx,1); setCart(c); localStorage.setItem('tiffino_cart', JSON.stringify(c));
  }

  async function checkout(){
    const user = JSON.parse(localStorage.getItem('tiffino_user')||'null');
    if(!user){ alert('Please login first'); nav('/login'); return; }
    const body = { userId: user.id, items: cart.map(c=>({ foodId:c.foodId, quantity:c.quantity })) };
    try{
      const res = await axios.post((process.env.REACT_APP_API_URL || 'http://localhost:8080') + '/api/orders', body);
      alert('Order placed: ' + res.data.id);
      localStorage.removeItem('tiffino_cart');
      setCart([]);
      nav('/');
    }catch(e){ alert('Order failed'); console.error(e); }
  }

  const total = cart.reduce((s,i)=>s + i.price*i.quantity, 0);

  return (
    <div>
      <h2>Your Cart</h2>
      {cart.length===0 ? <div>No items in cart</div> :
        <div>
          {cart.map((c,idx)=>(
            <div key={idx} className='card'>
              <img className='food-img' src={c.image} alt={c.name}/>
              <div style={{flex:1}}>{c.name} x {c.quantity} = ₹{c.price*c.quantity}</div>
              <div><button className='button' onClick={()=>remove(idx)}>Remove</button></div>
            </div>
          ))}
          <div style={{marginTop:12}}>Total: ₹{total}</div>
          <button className='button' onClick={checkout} style={{marginTop:8}}>Place Order</button>
        </div>
      }
    </div>
  );
}
