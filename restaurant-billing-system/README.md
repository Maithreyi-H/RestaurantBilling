# Restaurant Billing System

## Overview
The Restaurant Billing System is a web application designed to facilitate the billing process in a restaurant. It provides a user-friendly interface for customers to view menu items, manage their orders, and generate bills. Additionally, it includes an admin panel for managing menu items and viewing orders.

## Features
- **Customer Billing Interface**: 
  - Display menu items with name, price, and category.
  - Add/remove items to/from the cart dynamically.
  - Select item quantities and auto-calculate prices.
  - Show subtotal, tax, and total amounts.
  - Generate a final bill.

- **Admin Panel**:
  - Add, edit, and delete menu items.
  - View all orders placed by customers.
  - Store data in a MySQL database.

- **Bill Generation**:
  - Generate invoices in HTML format.
  - Save bill details in the database.

## Technologies Used
- **Frontend**: ReactJS, HTML5, CSS3, JavaScript
- **Backend**: Java Servlets, JSP, JDBC
- **Database**: MySQL
- **Data Formats**: JSON for API communication, XML for configuration

## Project Structure
```
restaurant-billing-system
├── frontend
│   ├── public
│   │   ├── index.html
│   │   └── manifest.json
│   ├── src
│   │   ├── components
│   │   │   ├── Menu.jsx
│   │   │   ├── Cart.jsx
│   │   │   ├── Bill.jsx
│   │   │   └── AdminPanel.jsx
│   │   ├── services
│   │   │   └── apiService.js
│   │   ├── App.jsx
│   │   ├── index.js
│   │   └── styles.css
│   ├── package.json
│   └── README.md
├── backend
│   ├── src
│   │   ├── controller
│   │   │   ├── AddMenuServlet.java
│   │   │   ├── GetMenuServlet.java
│   │   │   ├── OrderServlet.java
│   │   │   └── BillServlet.java
│   │   ├── dao
│   │   │   ├── MenuDao.java
│   │   │   ├── OrderDao.java
│   │   │   └── BillDao.java
│   │   ├── model
│   │   │   ├── MenuItem.java
│   │   │   ├── Order.java
│   │   │   └── Bill.java
│   │   └── util
│   │       ├── DBConnection.java
│   │       └── XMLParser.java
│   ├── webapp
│   │   ├── WEB-INF
│   │   │   ├── web.xml
│   │   │   └── jsp
│   │   │       ├── admin.jsp
│   │   │       ├── bill.jsp
│   │   │       └── invoice.jsp
│   │   └── index.jsp
│   ├── pom.xml
│   └── README.md
├── database
│   ├── schema.sql
│   └── sample-data.sql
└── README.md
```

## Setup Instructions

### Prerequisites
- Java Development Kit (JDK)
- Apache Tomcat Server
- MySQL Database
- Node.js and npm

### Backend Setup
1. Clone the repository.
2. Navigate to the `backend` directory.
3. Import the project into your IDE.
4. Configure the database connection in `DBConnection.java`.
5. Run the SQL scripts in `database/schema.sql` and `database/sample-data.sql` to set up the database.
6. Deploy the application on Apache Tomcat.

### Frontend Setup
1. Navigate to the `frontend` directory.
2. Install dependencies using npm:
   ```
   npm install
   ```
3. Start the React application:
   ```
   npm start
   ```

### Accessing the Application
- Open your web browser and go to `http://localhost:3000` for the frontend.
- Access the backend API through `http://localhost:8080` (or the port configured in Tomcat).

## Conclusion
This Restaurant Billing System provides a comprehensive solution for managing restaurant billing processes, enhancing both customer experience and administrative efficiency.