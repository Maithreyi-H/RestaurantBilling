import axios from 'axios';

const API_BASE_URL = 'http://localhost:8080/restaurant-billing-system/api';

export const getMenuItems = async () => {
    try {
        const response = await axios.get(`${API_BASE_URL}/menu`);
        return response.data;
    } catch (error) {
        console.error('Error fetching menu items:', error);
        throw error;
    }
};

export const addMenuItem = async (menuItem) => {
    try {
        const response = await axios.post(`${API_BASE_URL}/menu`, menuItem);
        return response.data;
    } catch (error) {
        console.error('Error adding menu item:', error);
        throw error;
    }
};

export const updateMenuItem = async (menuItem) => {
    try {
        const response = await axios.put(`${API_BASE_URL}/menu/${menuItem.id}`, menuItem);
        return response.data;
    } catch (error) {
        console.error('Error updating menu item:', error);
        throw error;
    }
};

export const deleteMenuItem = async (id) => {
    try {
        const response = await axios.delete(`${API_BASE_URL}/menu/${id}`);
        return response.data;
    } catch (error) {
        console.error('Error deleting menu item:', error);
        throw error;
    }
};

export const submitOrder = async (order) => {
    try {
        const response = await axios.post(`${API_BASE_URL}/order`, order);
        return response.data;
    } catch (error) {
        console.error('Error submitting order:', error);
        throw error;
    }
};

export const generateBill = async (bill) => {
    try {
        const response = await axios.post(`${API_BASE_URL}/bill`, bill);
        return response.data;
    } catch (error) {
        console.error('Error generating bill:', error);
        throw error;
    }
};