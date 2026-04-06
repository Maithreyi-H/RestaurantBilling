# Restaurant Billing System - Backend Documentation

## Overview
The Restaurant Billing System is a web application designed to manage restaurant billing processes. It consists of a frontend built with ReactJS and a backend developed using Java Servlets, JSP, and JDBC. This document provides an overview of the backend structure, setup instructions, and usage.

## Project Structure
The backend is organized as follows:

```
backend
├── src
│   ├── controller
│   │   ├── AddMenuServlet.java
│   │   ├── GetMenuServlet.java
│   │   ├── OrderServlet.java
│   │   └── BillServlet.java
│   ├── dao
│   │   ├── MenuDao.java
│   │   ├── OrderDao.java
│   │   └── BillDao.java
│   ├── model
│   │   ├── MenuItem.java
│   │   ├── Order.java
│   │   └── Bill.java
│   └── util
│       ├── DBConnection.java
│       └── XMLParser.java
├── webapp
│   ├── WEB-INF
│   │   ├── web.xml
│   │   └── jsp
│   │       ├── admin.jsp
│   │       ├── bill.jsp
│   │       └── invoice.jsp
│   └── index.jsp
├── pom.xml
└── README.md
```

## Setup Instructions

### Prerequisites
- Java Development Kit (JDK) 8 or higher
- Apache Tomcat server
- MySQL database
- Maven

### Database Setup
1. Create a MySQL database named `restaurant_billing`.
2. Run the SQL scripts located in the `database` folder:
   - `schema.sql` to create the necessary tables.
   - `sample-data.sql` to insert sample data.

### Backend Setup
1. Clone the repository:
   ```
   git clone https://github.com/Maithreyi-H/RestaurantBilling.git
   ```
2. Navigate to the `backend` directory:
   ```
   cd restaurant-billing-system/backend
   ```
3. Build the project using Maven:
   ```
   mvn clean install
   ```
4. Deploy the application on Apache Tomcat:
   - Copy the `webapp` folder to the `webapps` directory of your Tomcat installation.
   - Start the Tomcat server.

### Accessing the Application
- The backend can be accessed at `http://localhost:8080/restaurant-billing-system/`.
- Use the following endpoints for API interactions:
  - `GET /menu` - Retrieve menu items.
  - `POST /order` - Submit an order.
  - `GET /bill` - Generate and retrieve the bill.

## Usage
- The application allows admins to manage menu items through the admin panel.
- Customers can view the menu, add items to their cart, and generate bills.

## Conclusion
This backend documentation provides a comprehensive guide to setting up and using the Restaurant Billing System. For further assistance, please refer to the frontend documentation or contact the project maintainers.