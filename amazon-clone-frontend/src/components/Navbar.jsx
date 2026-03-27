import { MagnifyingGlassIcon, ShoppingCartIcon } from '@heroicons/react/16/solid';
import React from 'react';
import { Link, useNavigate } from 'react-router-dom';
import { useCart } from '../context/CartContext';

const Navbar = () => {
    const { cartCount } = useCart();
    const navigate = useNavigate();
    const token = localStorage.getItem('token');

    const handleLogout = (e) => {
        e.stopPropagation(); // Prevents clicking "Logout" from also triggering the "Sign In" redirect
        localStorage.removeItem('token');
        navigate('/login');
        window.location.reload();
    };

    return (
        <nav className='bg-[#131921] text-white flex items-center p-2 sticky top-0 z-50 h-16 w-full'>
            {/* Logo - Added flex-shrink-0 to prevent squishing */}
            <Link to="/" className="shrink-0">
                <img 
                    className='w-24 md:w-28 object-contain cursor-pointer mt-2 mx-4' 
                    src="http://pngimg.com/uploads/amazon/amazon_PNG11.png" 
                    alt="amazon logo" 
                />
            </Link>

            {/* Search Bar */}
            <div className='flex flex-1 items-center bg-white rounded-md overflow-hidden hover:ring-2 hover:ring-orange-400 mx-4'>
                <input 
                    type="text" 
                    className='h-10 p-2 w-full text-black outline-none px-4' 
                    placeholder="Search Amazon"
                />
                <div className='h-10 w-12 flex shrink-0 items-center justify-center bg-[#febd69] cursor-pointer hover:bg-[#f3a847]'>
                    {/* Increased size from h-2 to h-6 */}
                    <MagnifyingGlassIcon className='h-6 w-6 text-black' />
                </div>
            </div>

            {/* Right Side Nav */}
            <div className='flex items-center space-x-4 mx-4调节 whitespace-nowrap'>
                {/* Account Link */}
                <div 
                    onClick={!token ? () => navigate('/login') : undefined}
                    className='cursor-pointer border border-transparent hover:border-white p-1 px-2 leading-tight flex flex-col justify-center'
                >
                    <p className='text-xs'>Hello, {token ? "User" : "Sign in"}</p>
                    {token ? (
                        <button onClick={handleLogout} className='text-sm font-bold text-orange-400 hover:underline text-left'>
                            Sign Out
                        </button>
                    ) : (
                        <p className='text-sm font-bold'>Account & Lists</p>
                    )}
                </div>

                {/* Orders */}
                <div className='hidden md:block cursor-pointer border border-transparent hover:border-white p-1 px-2 leading-tight'>
                    <p className='text-xs'>Returns</p>
                    <p className='text-sm font-bold'>& Orders</p>
                </div>

                {/* Cart */}
                <Link to="/cart" className="flex items-center border border-transparent hover:border-white p-1 px-2 relative h-full">
                    <div className="relative">
                        <ShoppingCartIcon className='h-8 w-8'/>
                        <span className='absolute -top-1 right-0 bg-orange-500 text-[#131921] rounded-full h-5 w-5 flex items-center justify-center text-xs font-bold'>
                            {cartCount || 0}
                        </span>
                    </div>
                    <p className='text-sm font-bold self-end mb-1 ml-1 hidden md:inline'>Cart</p>
                </Link>
            </div>
        </nav>
    );
};

export default Navbar;