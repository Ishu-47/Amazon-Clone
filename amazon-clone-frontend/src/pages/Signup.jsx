import React, { useState } from 'react'
import { useNavigate, Link } from 'react-router-dom';
import API from '../api/axios';

const Signup = () => {
    const [formData, setFormData] = useState({username: '', email: '', password: ''});
    const [error, setError] = useState('');
    const navigate = useNavigate();

    const handleSignup = async (e) => {
      e.preventDefault();
      try{
        await API.post('auth/signup', formData);
        alert("Account created! Please login.");
        navigate('/login');
      } catch (err){
        setError("Signup failed. Username might be taken.");
      }
    };

  return (
    <div className="flex flex-col items-center pt-10 min-h-screen bg-white text-black">
      <Link to="/"><img className="w-28 mb-6" src="https://upload.wikimedia.org/wikipedia/commons/a/a9/Amazon_logo.svg" alt="logo" /></Link>
      
      <div className="w-[350px] p-6 border border-gray-300 rounded-md shadow-sm">
        <h1 className="text-3xl font-normal mb-4">Create Account</h1>
        {error && <p className="text-red-600 text-sm mb-2">{error}</p>}

        <form onSubmit={handleSignup} className="flex flex-col">
          <label className="text-sm font-bold mb-1">Your name (Username)</label>
          <input type="text" required className="border border-gray-400 p-2 mb-3 rounded-sm outline-none focus:border-orange-500"
            value={formData.username} onChange={(e) => setFormData({...formData, username: e.target.value})} />
          
          <label className="text-sm font-bold mb-1">Email</label>
          <input type="email" required className="border border-gray-400 p-2 mb-3 rounded-sm outline-none focus:border-orange-500"
            value={formData.email} onChange={(e) => setFormData({...formData, email: e.target.value})} />
          
          <label className="text-sm font-bold mb-1">Password</label>
          <input type="password" placeholder="At least 6 characters" required className="border border-gray-400 p-2 mb-4 rounded-sm outline-none focus:border-orange-500"
            value={formData.password} onChange={(e) => setFormData({...formData, password: e.target.value})} />
          
          <button className="bg-yellow-400 hover:bg-yellow-500 border border-yellow-600 py-1.5 rounded-sm text-sm font-medium">
            Verify email (Signup)
          </button>
        </form>

        <p className="text-xs mt-6 text-gray-600">Already have an account? <Link to="/login" className="text-blue-700 hover:underline">Sign in</Link></p>
      </div>
    </div>
  );
};

export default Signup
