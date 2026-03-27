import React from 'react';
import Rating from './Rating';
import { useCart } from '../context/CartContext';

const ProductCard = ({ product }) => {
  const { addToCart } = useCart();
  const defaultImage = "https://png.pngtree.com/png-vector/20220614/ourlarge/pngtree-white-studio-background-empty-gray-png-image_5075863.png";

  return (
    <div className='bg-white p-5 rounded-md shadow-sm border border-gray-200 flex flex-col transition-transform hover:scale-105'>

      {/* Product Image */}
      <div className='h-48 w-full bg-gray-100 mb-4 flex items-center justify-center rounded'>
        <img
          src={product?.imageUrl || "https://png.pngtree.com/png-vector/20220614/ourlarge/pngtree-white-studio-background-empty-gray-png-image_5075863.png"}
          alt={product?.name || "Product Image"}
          className="w-40 h-40 object-contain"
          onError={(e) => { e.target.src = defaultImage; }}
        />
      </div>

      {/* Product Name */}
      <h2 className='text-lg font-bold text-gray-800 line-clamp-2 mb-1'>
        {product.name}
      </h2>

      {/* Rating */}
      <Rating rate={product.rating} count={product.reviewCount} />

      {/* Price */}
      <p className='text-2xl font-bold text-gray-900 mb-4'>
        <span className='text-sm font-normal mr-1'>$</span>
        {product.price}
      </p>

      {/* Button */}
      <button
        onClick={() => addToCart(product) }
        className='mt-auto bg-yellow-400 hover:bg-yellow-500 text-black py-2 px-4 rounded-full font-medium transition-colors'
      >

        Add to Cart
      </button>
      

    </div>
  );
};

export default ProductCard;
