import React, { useState, useEffect } from 'react';
import { BrowserRouter as Router, Route, Switch } from 'react-router-dom';
import Menu from './components/Menu';
import Cart from './components/Cart';
import Bill from './components/Bill';
import AdminPanel from './components/AdminPanel';
import './styles.css';

const App = () => {
  const [menuItems, setMenuItems] = useState([]);
  const [cartItems, setCartItems] = useState([]);

  useEffect(() => {
    fetchMenuItems();
  }, []);

  const fetchMenuItems = async () => {
    const response = await fetch('/api/menu');
    const data = await response.json();
    setMenuItems(data);
  };

  const addToCart = (item) => {
    setCartItems((prevItems) => {
      const existingItem = prevItems.find((cartItem) => cartItem.id === item.id);
      if (existingItem) {
        return prevItems.map((cartItem) =>
          cartItem.id === item.id ? { ...cartItem, quantity: cartItem.quantity + 1 } : cartItem
        );
      }
      return [...prevItems, { ...item, quantity: 1 }];
    });
  };

  const removeFromCart = (id) => {
    setCartItems((prevItems) => prevItems.filter((item) => item.id !== id));
  };

  return (
    <Router>
      <div className="app">
        <h1>Restaurant Billing System</h1>
        <Switch>
          <Route path="/" exact>
            <Menu menuItems={menuItems} addToCart={addToCart} />
            <Cart cartItems={cartItems} removeFromCart={removeFromCart} />
          </Route>
          <Route path="/bill">
            <Bill cartItems={cartItems} />
          </Route>
          <Route path="/admin">
            <AdminPanel />
          </Route>
        </Switch>
      </div>
    </Router>
  );
};

export default App;