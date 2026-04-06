import React, { useEffect, useState } from 'react';
import apiService from '../services/apiService';

const Menu = ({ addToCart }) => {
    const [menuItems, setMenuItems] = useState([]);

    useEffect(() => {
        const fetchMenuItems = async () => {
            const items = await apiService.getMenuItems();
            setMenuItems(items);
        };

        fetchMenuItems();
    }, []);

    return (
        <div className="menu">
            <h2>Menu</h2>
            <div className="menu-items">
                {menuItems.map(item => (
                    <div key={item.id} className="menu-item">
                        <h3>{item.name}</h3>
                        <p>Category: {item.category}</p>
                        <p>Price: ${item.price.toFixed(2)}</p>
                        <button onClick={() => addToCart(item)}>Add to Cart</button>
                    </div>
                ))}
            </div>
        </div>
    );
};

export default Menu;