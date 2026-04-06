import React from 'react';

const Bill = ({ cartItems, totalAmount, onGenerateBill }) => {
    const handleGenerateBill = () => {
        onGenerateBill();
    };

    return (
        <div className="bill-container">
            <h2>Final Bill</h2>
            <table className="bill-table">
                <thead>
                    <tr>
                        <th>Item Name</th>
                        <th>Quantity</th>
                        <th>Price</th>
                    </tr>
                </thead>
                <tbody>
                    {cartItems.map((item, index) => (
                        <tr key={index}>
                            <td>{item.name}</td>
                            <td>{item.quantity}</td>
                            <td>${(item.price * item.quantity).toFixed(2)}</td>
                        </tr>
                    ))}
                </tbody>
            </table>
            <div className="total-amount">
                <h3>Total Amount: ${totalAmount.toFixed(2)}</h3>
            </div>
            <button onClick={handleGenerateBill} className="generate-bill-button">
                Generate Bill
            </button>
        </div>
    );
};

export default Bill;