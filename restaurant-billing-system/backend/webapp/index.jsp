<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Restaurant Billing System</title>
    <link rel="stylesheet" href="styles.css">
</head>
<body>
    <header>
        <h1>Welcome to the Restaurant Billing System</h1>
        <nav>
            <ul>
                <li><a href="WEB-INF/jsp/admin.jsp">Admin Panel</a></li>
                <li><a href="WEB-INF/jsp/bill.jsp">View Bill</a></li>
                <li><a href="WEB-INF/jsp/invoice.jsp">Generate Invoice</a></li>
            </ul>
        </nav>
    </header>
    <main>
        <h2>Menu</h2>
        <div id="menu-items">
            <!-- Menu items will be dynamically loaded here -->
        </div>
        <h2>Your Cart</h2>
        <div id="cart">
            <!-- Cart items will be dynamically loaded here -->
        </div>
        <h2>Final Bill</h2>
        <div id="final-bill">
            <!-- Final bill will be displayed here -->
        </div>
    </main>
    <footer>
        <p>&copy; 2023 Restaurant Billing System</p>
    </footer>
    <script src="scripts.js"></script>
</body>
</html>