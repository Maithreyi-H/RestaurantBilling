import React, { useState } from 'react';
import './Cart.css'; // Assuming you have a CSS file for styling

const Cart = ({ cartItems, onRemoveItem, onGenerateBill }) => {
    const [taxRate] = useState(0.1); // Example tax rate of 10%

    const calculateSubtotal = () => {
        return cartItems.reduce((total, item) => total + item.price * item.quantity, 0);
    };

    const calculateTax = (subtotal) => {
        return subtotal * taxRate;
    };

    const calculateTotal = (subtotal, tax) => {
        return subtotal + tax;
    };

    const subtotal = calculateSubtotal();
    const tax = calculateTax(subtotal);
    const total = calculateTotal(subtotal, tax);

    return (
        <div className="cart">
            <h2>Your Cart</h2>
            <table>
                <thead>
                    <tr>
                        <th>Item</th>
                        <th>Quantity</th>
                        <th>Price</th>
                        <th>Action</th>
                    </tr>
                </thead>
                <tbody>
                    {cartItems.map((item) => (
                        <tr key={item.id}>
                            <td>{item.name}</td>
                            <td>{item.quantity}</td>
                            <td>${(item.price * item.quantity).toFixed(2)}</td>
                            <td>
                                <button onClick={() => onRemoveItem(item.id)}>Remove</button>
                            </td>
                        </tr>
                    ))}
                </tbody>
            </table>
            <div className="summary">
                <p>Subtotal: ${subtotal.toFixed(2)}</p>
                <p>Tax (10%): ${tax.toFixed(2)}</p>
                <p>Total: ${total.toFixed(2)}</p>
            </div>
            <button onClick={onGenerateBill}>Generate Bill</button>
        </div>
    );
};

export default Cart;