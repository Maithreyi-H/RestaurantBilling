package controller;

import model.Order;
import dao.OrderDao;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/order")
public class OrderServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private OrderDao orderDao;

    public void init() {
        orderDao = new OrderDao();
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String itemId = request.getParameter("item_id");
        String quantityStr = request.getParameter("quantity");
        double totalPrice = Double.parseDouble(request.getParameter("total_price"));

        int quantity = Integer.parseInt(quantityStr);
        Order order = new Order(itemId, quantity, totalPrice);

        try {
            orderDao.addOrder(order);
            response.setStatus(HttpServletResponse.SC_OK);
            response.getWriter().write("Order placed successfully.");
        } catch (Exception e) {
            response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            response.getWriter().write("Error placing order: " + e.getMessage());
        }
    }
}