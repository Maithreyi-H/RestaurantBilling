<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Admin Panel - Restaurant Billing System</title>
    <link rel="stylesheet" type="text/css" href="<%= request.getContextPath() %>/styles.css">
</head>
<body>
    <div class="admin-panel">
        <h1>Admin Panel</h1>
        <h2>Manage Menu Items</h2>
        <form id="menuForm" action="<%= request.getContextPath() %>/AddMenuServlet" method="post">
            <label for="name">Item Name:</label>
            <input type="text" id="name" name="name" required>
            <label for="category">Category:</label>
            <input type="text" id="category" name="category" required>
            <label for="price">Price:</label>
            <input type="number" id="price" name="price" required step="0.01">
            <button type="submit">Add Menu Item</button>
        </form>

        <h2>Current Menu Items</h2>
        <table id="menuTable">
            <thead>
                <tr>
                    <th>ID</th>
                    <th>Name</th>
                    <th>Category</th>
                    <th>Price</th>
                    <th>Actions</th>
                </tr>
            </thead>
            <tbody>
                <%
                    // Fetch menu items from the database and display them
                    List<MenuItem> menuItems = (List<MenuItem>) request.getAttribute("menuItems");
                    for (MenuItem item : menuItems) {
                %>
                <tr>
                    <td><%= item.getId() %></td>
                    <td><%= item.getName() %></td>
                    <td><%= item.getCategory() %></td>
                    <td><%= item.getPrice() %></td>
                    <td>
                        <form action="<%= request.getContextPath() %>/DeleteMenuServlet" method="post">
                            <input type="hidden" name="id" value="<%= item.getId() %>">
                            <button type="submit">Delete</button>
                        </form>
                    </td>
                </tr>
                <%
                    }
                %>
            </tbody>
        </table>

        <h2>View Orders</h2>
        <table id="ordersTable">
            <thead>
                <tr>
                    <th>Order ID</th>
                    <th>Item ID</th>
                    <th>Quantity</th>
                    <th>Total Price</th>
                </tr>
            </thead>
            <tbody>
                <%
                    // Fetch orders from the database and display them
                    List<Order> orders = (List<Order>) request.getAttribute("orders");
                    for (Order order : orders) {
                %>
                <tr>
                    <td><%= order.getOrderId() %></td>
                    <td><%= order.getItemId() %></td>
                    <td><%= order.getQuantity() %></td>
                    <td><%= order.getTotalPrice() %></td>
                </tr>
                <%
                    }
                %>
            </tbody>
        </table>
    </div>
</body>
</html>