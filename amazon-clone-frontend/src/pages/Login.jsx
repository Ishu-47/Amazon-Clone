import API from '../api/axios';
import React, { useState } from 'react'
import { Link, useNavigate } from 'react-router-dom';
const Login = () => {
    const [username, setUsername] = useState('');
    const [password, setPassword] = useState('');
    const [error, setError] = useState('');
    const navigate = useNavigate();
    

    const handleLogin = async (e) => {
        e.preventDefault();
        setError('');

        try {
            const response = await API.post('/auth/login', { username, password });
            localStorage.setItem('token', response.data);

            API.defaults.headers.common['Authorization'] = `Bearer ${response.data}`;
            navigate('/');

            window.location.reload();
        } catch (err) {
            setError("Invalid username or password. Please try again");
            console.error("Login Error:", err);
        }
    };
    return (
        <div className='flex flex-col items-center pt-10 min-h-screen bg-white text-black'>
            <Link to="/">
                <img className='w-28 mb-6 object-contain' src="https://upload.wikimedia.org/wikipedia/commons/a/a9/Amazon_logo.svg" alt="amazon logo" /></Link>
            <div className='w=[350px] p-6 border border-gray-300 rounded-md shadow-sm'>
                <h1 className='text-3xl font-normal mb-4'>Sign-In</h1>
                {error && (
                    <div className='bg-red-50 border border-red-400 text-red-700 px-3 py-2 rounded text-sm mb-4'>
                        {error}
                    </div>
                )}
                <form onSubmit={handleLogin} className='flex flex-col'>
                    <label className='text-sm font-bold mb-1 ml-1 text-gray-800'>Username</label>
                    <input type="text"
                        required className='border border-gray-400 p-2 mb-3 rounded-sm focus:border-orange-500 outline-none shadow-sm text-black' value={username} onChange={(e) => setUsername(e.target.value)} />
                    <label className='text-sm font-bold mb-1 ml-1 text-gray-800'>Password</label>
                    <input type="password"
                    required className='border border-gray-400 p-2 mb-4 rounded-sm focus:border-orange-500 outline-none shadow-sm text-black'
                    value={password}
                    onChange={(e) => setPassword(e.target.value)}
                     />
                     <button className='bg-yellow-500 border border-yellow-600 py-1.5 rounded-sm text-sm font-medium text-black shadow-sm active:bg-yellow-600'>Sign In</button>
                </form>
                <p className='text-xs mt-6 text-gray-600 leading-normal'>
                    By continuing, you agree to Amazon's <span className='text-blue-700 hover:underline cursor-pointer'>Conditions of Use</span> and <span className='text-blue-700 hover:underline cursor-pointer'>Privacy Notice</span>.

                </p>
            </div>
            <div className='w-[350px] mt-6'>
                <div className='relative flex py-2 items-center'>
                    <div className='grow border-t border-gray-300'></div>
                    <span className='shrink mx-4 text-gray-400 text-xs uppercase font-semibold'>New to Amazon?</span>
                    <div className='grow border-t border-gray-300'></div>

                </div>
                <button onClick={() => navigate('/signup')} className='w-full mt-2 bg-gray-100 hover:bg-gray-200 border border-gray-400 py-1 rounded-sm text-sm shadow-sm text-black'>
                    Create your Amazon account
                </button>
            </div>

        </div>
    )
}

export default Login
