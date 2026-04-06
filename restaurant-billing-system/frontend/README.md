# Restaurant Billing System - Frontend Documentation

## Overview
The Restaurant Billing System is a web application designed to manage restaurant billing processes. This frontend is built using ReactJS and provides a user-friendly interface for customers and administrators.

## Features
- **Customer Billing Interface**: 
  - View menu items with name, price, and category.
  - Add/remove items to/from the cart dynamically.
  - Select item quantities and auto-calculate prices.
  - Display subtotal, tax, and total amounts.
  - Generate and view the final bill.

- **Admin Panel**: 
  - Add, edit, and delete menu items.
  - View all orders placed by customers.

## Project Structure
```
frontend
├── public
│   ├── index.html
│   └── manifest.json
├── src
│   ├── components
│   │   ├── Menu.jsx
│   │   ├── Cart.jsx
│   │   ├── Bill.jsx
│   │   └── AdminPanel.jsx
│   ├── services
│   │   └── apiService.js
│   ├── App.jsx
│   ├── index.js
│   └── styles.css
├── package.json
└── README.md
```

## Installation
1. Clone the repository:
   ```
   git clone https://github.com/Maithreyi-H/RestaurantBilling.git
   ```
2. Navigate to the frontend directory:
   ```
   cd restaurant-billing-system/frontend
   ```
3. Install the dependencies:
   ```
   npm install
   ```

## Running the Application
To start the development server, run:
```
npm start
```
This will launch the application in your default web browser at `http://localhost:3000`.

## Components
- **Menu**: Displays the list of menu items.
- **Cart**: Manages the shopping cart and displays selected items.
- **Bill**: Generates and displays the final bill.
- **AdminPanel**: Interface for admin functionalities.

## API Integration
The frontend communicates with the backend using RESTful APIs. The `apiService.js` file contains functions for making API calls to handle menu item retrieval, order submission, and bill generation.

## Styling
The application uses CSS for styling, located in `styles.css`. It employs Flexbox and Grid layouts for a responsive design.

## Contributing
Feel free to submit issues or pull requests for improvements or bug fixes.

## License
This project is licensed under the MIT License.