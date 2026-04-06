<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Bill Summary</title>
    <link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/styles.css">
</head>
<body>
    <div class="bill-container">
        <h1>Bill Summary</h1>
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
                    double totalAmount = 0.0;
                    for (Order order : orders) {
                        MenuItem menuItem = (MenuItem) request.getAttribute("menuItem" + order.getItemId());
                        double itemTotal = menuItem.getPrice() * order.getQuantity();
                        totalAmount += itemTotal;
                %>
                <tr>
                    <td><%= menuItem.getName() %></td>
                    <td><%= order.getQuantity() %></td>
                    <td><%= String.format("%.2f", itemTotal) %></td>
                </tr>
                <%
                    }
                %>
            </tbody>
        </table>
        <div class="total">
            <h2>Total Amount: <%= String.format("%.2f", totalAmount) %></h2>
        </div>
        <div class="bill-footer">
            <p>Thank you for dining with us!</p>
        </div>
    </div>
</body>
</html>