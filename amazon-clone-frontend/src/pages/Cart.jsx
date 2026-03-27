import React from 'react';
import { useCart } from '../context/CartContext';
import Navbar from '../components/Navbar';

const Cart = () => {
  // Pull functions from context - ensure these match your CartContext.js exactly
  const { cartItems = [], cartCount = 0, removeCart, updateQuantity } = useCart();

  // Calculate the total using the subTotal field provided by your CartItemDTO
  const subtotal = cartItems.reduce((acc, item) => acc + (item.subTotal || item.subtotal || 0), 0);
  
  // Kept your original working image link
  const defaultImage = "https://png.pngtree.com/png-vector/20220614/ourlarge/pngtree-white-studio-background-empty-gray-png-image_5075863.png";

  return (
    <div className="bg-gray-100 min-h-screen">
      <Navbar />

      <div className="max-w-7xl mx-auto p-4 flex flex-col lg:flex-row gap-4">
        {/* Shopping Cart List */}
        <div className="flex-1 bg-white p-6 shadow-sm">
          <h1 className="text-2xl font-semibold border-b pb-4 mb-4">Shopping Cart</h1>

          {cartItems.length === 0 ? (
            <div className="py-10 text-center">
              <p className="text-gray-500 mb-4">Your Amazon Cart is empty.</p>
              <a href="/" className="text-blue-600 hover:underline">Continue Shopping</a>
            </div>
          ) : (
            cartItems.map((item, index) => (
              /* Use item.productId from our updated DTO */
              <div key={item.productId || index} className="flex border-b py-4 gap-4">
                
                <div className="w-40 h-40 shrink-0 bg-gray-50 flex items-center justify-center rounded">
                  <img
                    src={item.imageUrl || defaultImage}
                    alt={item.productName}
                    className="max-w-full max-h-full object-contain"
                    onError={(e) => { e.target.src = defaultImage; }}
                  />
                </div>

                <div className="flex-1">
                  <h2 className="text-lg font-medium text-blue-700 hover:underline cursor-pointer">
                    {item.productName}
                  </h2>
                  <p className="text-green-700 text-xs my-1 font-bold">In Stock</p>
                  
                  {/* unitPrice from DTO */}
                  <p className="font-bold text-lg">${item.unitPrice?.toFixed(2)}</p>

                  <div className="flex items-center mt-2 space-x-4">
                    {/* Quantity Selector: Sends productId and the new integer value */}
                    <select 
                      value={item.quantity}
                      onChange={(e) => updateQuantity(item.productId, parseInt(e.target.value))}
                      className="text-sm bg-gray-100 border rounded-md px-2 py-1 shadow-sm focus:ring-1 focus:ring-yellow-500 outline-none cursor-pointer"
                    >
                      {[...Array(10).keys()].map(x => (
                        <option key={x + 1} value={x + 1}>Qty: {x + 1}</option>
                      ))}
                    </select>

                    <div className="h-4 w-px bg-gray-300"></div>

                    {/* Delete: Pass productId to the context function */}
                    <button 
                      onClick={() => removeCart(item.productId)}
                      className="text-xs text-blue-600 hover:underline"
                    >
                      Delete
                    </button>
                    
                    <div className="h-4 w-px bg-gray-300"></div>
                    
                    <button className="text-xs text-blue-600 hover:underline">
                      Save for later
                    </button>
                  </div>
                </div>

                {/* Right side of item: Show the subtotal for this specific item */}
                <div className="text-right font-bold text-lg">
                    ${item.subTotal?.toFixed(2)}
                </div>
              </div>
            ))
          )}
        </div>

        {/* Checkout Summary Sidebar */}
        <div className="w-full lg:w-80 bg-white p-6 h-fit shadow-sm border border-gray-100">
          <p className="text-lg">
            Subtotal ({cartCount} items): <span className="font-bold">${subtotal.toFixed(2)}</span>
          </p>
          
          <div className="flex items-center gap-2 mt-2 mb-4">
            <input type="checkbox" id="isGift" className="rounded border-gray-300" />
            <label htmlFor="isGift" className="text-sm text-gray-700">This order contains a gift</label>
          </div>

          <button 
            disabled={cartItems.length === 0}
            className={`w-full py-2 rounded-lg text-sm font-medium shadow-sm border transition-all ${
                cartItems.length === 0 
                ? "bg-gray-200 text-gray-400 cursor-not-allowed" 
                : "bg-yellow-400 hover:bg-yellow-500 border-yellow-500 text-black"
            }`}
          >
            Proceed to Checkout
          </button>
        </div>
      </div>
    </div>
  );
};

export default Cart;