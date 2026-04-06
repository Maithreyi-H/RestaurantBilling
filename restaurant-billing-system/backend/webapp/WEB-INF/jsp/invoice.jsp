<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Invoice</title>
    <link rel="stylesheet" type="text/css" href="styles.css">
</head>
<body>
    <div class="invoice-container">
        <h1>Invoice</h1>
        <p>Date: <%= request.getAttribute("date") %></p>
        <table>
            <thead>
                <tr>
                    <th>Item Name</th>
                    <th>Quantity</th>
                    <th>Price</th>
                </tr>
            </thead>
            <tbody>
                <%
                    List<Order> orders = (List<Order>) request.getAttribute("orders");
                    double totalAmount = 0;
                    for (Order order : orders) {
                        MenuItem item = (MenuItem) request.getAttribute("menuItem" + order.getItemId());
                        double price = item.getPrice() * order.getQuantity();
                        totalAmount += price;
                %>
                <tr>
                    <td><%= item.getName() %></td>
                    <td><%= order.getQuantity() %></td>
                    <td><%= price %></td>
                </tr>
                <%
                    }
                %>
            </tbody>
        </table>
        <h2>Total Amount: <%= totalAmount %></h2>
        <button onclick="window.print()">Print Invoice</button>
    </div>
</body>
</html>