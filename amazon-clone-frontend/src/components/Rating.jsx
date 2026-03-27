import React from 'react'

const Rating = ({rate, count}) => {
  return (
    <div className='flex items-center space-x-1'>
      {[1, 2, 3, 4, 5].map((star) => (
        <span key={star} className={star <= Math.round(rate) ?'text-yellow-500' : 'text-gray-300'}>
            ★
        </span>
      ))}
      <span className='text-blue-500 text-xs ml-2 hover:text-orange-600 cursor-pointer'>{count?.toLocaleString()}</span>

    </div>
  );
};

export default Rating;
