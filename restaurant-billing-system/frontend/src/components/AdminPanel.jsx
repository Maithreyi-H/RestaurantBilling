import React, { useEffect, useState } from 'react';
import apiService from '../services/apiService';

const AdminPanel = () => {
    const [menuItems, setMenuItems] = useState([]);
    const [newItem, setNewItem] = useState({ name: '', category: '', price: '' });
    const [editItem, setEditItem] = useState(null);

    useEffect(() => {
        fetchMenuItems();
    }, []);

    const fetchMenuItems = async () => {
        const items = await apiService.getMenuItems();
        setMenuItems(items);
    };

    const handleAddItem = async (e) => {
        e.preventDefault();
        await apiService.addMenuItem(newItem);
        setNewItem({ name: '', category: '', price: '' });
        fetchMenuItems();
    };

    const handleEditItem = (item) => {
        setEditItem(item);
        setNewItem({ name: item.name, category: item.category, price: item.price });
    };

    const handleUpdateItem = async (e) => {
        e.preventDefault();
        await apiService.updateMenuItem({ ...editItem, ...newItem });
        setEditItem(null);
        setNewItem({ name: '', category: '', price: '' });
        fetchMenuItems();
    };

    const handleDeleteItem = async (id) => {
        await apiService.deleteMenuItem(id);
        fetchMenuItems();
    };

    return (
        <div className="admin-panel">
            <h2>Admin Panel</h2>
            <form onSubmit={editItem ? handleUpdateItem : handleAddItem}>
                <input
                    type="text"
                    placeholder="Name"
                    value={newItem.name}
                    onChange={(e) => setNewItem({ ...newItem, name: e.target.value })}
                    required
                />
                <input
                    type="text"
                    placeholder="Category"
                    value={newItem.category}
                    onChange={(e) => setNewItem({ ...newItem, category: e.target.value })}
                    required
                />
                <input
                    type="number"
                    placeholder="Price"
                    value={newItem.price}
                    onChange={(e) => setNewItem({ ...newItem, price: e.target.value })}
                    required
                />
                <button type="submit">{editItem ? 'Update Item' : 'Add Item'}</button>
            </form>
            <h3>Menu Items</h3>
            <ul>
                {menuItems.map(item => (
                    <li key={item.id}>
                        {item.name} - {item.category} - ${item.price}
                        <button onClick={() => handleEditItem(item)}>Edit</button>
                        <button onClick={() => handleDeleteItem(item.id)}>Delete</button>
                    </li>
                ))}
            </ul>
        </div>
    );
};

export default AdminPanel;