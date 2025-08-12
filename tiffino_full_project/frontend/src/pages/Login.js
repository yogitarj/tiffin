import React, {useState} from 'react';
import axios from 'axios';
import { useNavigate } from 'react-router-dom';

export default function Login(){
  const [email,setEmail] = useState(''); const [password,setPassword] = useState('');
  const nav = useNavigate();

  async function doLogin(e){
    e.preventDefault();
    try{
      const res = await axios.post((process.env.REACT_APP_API_URL || 'http://localhost:8080') + '/api/auth/login', { email, password });
      localStorage.setItem('tiffino_user', JSON.stringify(res.data));
      alert('Logged in');
      nav('/');
    }catch(err){ alert('Login failed'); console.error(err); }
  }

  return (
    <form onSubmit={doLogin} style={{maxWidth:400}}>
      <h2>Login</h2>
      <input placeholder='email' value={email} onChange={e=>setEmail(e.target.value)} style={{width:'100%',padding:8,marginBottom:8}}/>
      <input placeholder='password' type='password' value={password} onChange={e=>setPassword(e.target.value)} style={{width:'100%',padding:8,marginBottom:8}}/>
      <button className='button' type='submit'>Login</button>
    </form>
  );
}
