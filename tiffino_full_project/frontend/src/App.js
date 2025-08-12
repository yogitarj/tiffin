import React from 'react';
import { Routes, Route, Link } from 'react-router-dom';
import Home from './pages/Home';
import Cart from './pages/Cart';
import Login from './pages/Login';
import Checkout from './pages/Checkout';

export default function App(){
  return (
    <div>
      <header className='header'>
        <div className='logo'><img src='/images/logo.png' style={{width:36}} alt='logo'/>Tiffino</div>
        <nav>
          <Link to='/' style={{color:'white', marginRight:12}}>Home</Link>
          <Link to='/cart' style={{color:'white', marginRight:12}}>Cart</Link>
          <Link to='/login' style={{color:'white'}}>Login</Link>
        </nav>
      </header>
      <main className='container'>
        <Routes>
          <Route path='/' element={<Home/>} />
          <Route path='/cart' element={<Cart/>} />
          <Route path='/login' element={<Login/>} />
          <Route path='/checkout' element={<Checkout/>} />
        </Routes>
      </main>
    </div>
  );
}
