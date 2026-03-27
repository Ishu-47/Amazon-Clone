import { createContext, useContext, useEffect, useState } from "react";
import API from '../api/axios';

const CartContext = createContext();

export const CartProvider = ({ children }) => {
    const [cartItems, setCartItems] = useState([]);

    const refreshCart = async () => {
        const token = localStorage.getItem('token');
        if (!token) return;

        try {
            const res = await API.get('/cart');
            const items = res.data.items || [];
            setCartItems(items);
        } catch (err) {
            console.error("Cart fetch failed", err);
            setCartItems([]);
        }
    };

    useEffect(() => {
        refreshCart();
    }, []);

    const addToCart = async (product) => {
        try {
            await API.post('/cart/add', {
                productId: product.id,
                quantity: 1,
            });
            await refreshCart();
        } catch (err) {
            console.error("Add to cart failed", err);
        }
        console.log("Adding Product to Cart:", product);
    };

    // 1. UPDATE QUANTITY
    const updateQuantity = async (productId, newQty) => {
        try {
            // Match the backend: URL is /update (or /decrease), method is PUT
            // Ensure the payload matches your CartRequest DTO
            await API.put(`/cart/update`, {
                productId: productId,
                quantity: newQty
            });

            await refreshCart();
        } catch (err) {
            console.error("Update quantity failed", err);
        }
    };

    // 2. REMOVE FROM CART
    const removeCart = async (productId) => {
        try {
            // Backend expects /api/cart/remove/{productId}
            await API.delete(`/cart/remove/${productId}`);
            await refreshCart();
        } catch (err) {
            console.error("Remove from cart failed", err);
        }
    };

    const cartCount = cartItems.reduce(
        (acc, item) => acc + item.quantity,
        0
    );

    return (
        <CartContext.Provider
            value={{
                cartItems,
                cartCount,
                addToCart,
                refreshCart,
                removeCart,
                updateQuantity
            }}
        >
            {children}
        </CartContext.Provider>
    );
};

export const useCart = () => useContext(CartContext);
