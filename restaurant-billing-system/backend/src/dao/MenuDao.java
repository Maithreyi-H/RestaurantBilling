package dao;

import model.MenuItem;
import util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MenuDao {

    private Connection connection;

    public MenuDao() {
        connection = DBConnection.getConnection();
    }

    public void addMenuItem(MenuItem menuItem) throws SQLException {
        String query = "INSERT INTO menu_items (name, category, price) VALUES (?, ?, ?)";
        try (PreparedStatement statement = connection.prepareStatement(query)) {
            statement.setString(1, menuItem.getName());
            statement.setString(2, menuItem.getCategory());
            statement.setDouble(3, menuItem.getPrice());
            statement.executeUpdate();
        }
    }

    public void updateMenuItem(MenuItem menuItem) throws SQLException {
        String query = "UPDATE menu_items SET name = ?, category = ?, price = ? WHERE id = ?";
        try (PreparedStatement statement = connection.prepareStatement(query)) {
            statement.setString(1, menuItem.getName());
            statement.setString(2, menuItem.getCategory());
            statement.setDouble(3, menuItem.getPrice());
            statement.setInt(4, menuItem.getId());
            statement.executeUpdate();
        }
    }

    public void deleteMenuItem(int id) throws SQLException {
        String query = "DELETE FROM menu_items WHERE id = ?";
        try (PreparedStatement statement = connection.prepareStatement(query)) {
            statement.setInt(1, id);
            statement.executeUpdate();
        }
    }

    public List<MenuItem> getAllMenuItems() throws SQLException {
        List<MenuItem> menuItems = new ArrayList<>();
        String query = "SELECT * FROM menu_items";
        try (Statement statement = connection.createStatement();
             ResultSet resultSet = statement.executeQuery(query)) {
            while (resultSet.next()) {
                MenuItem menuItem = new MenuItem();
                menuItem.setId(resultSet.getInt("id"));
                menuItem.setName(resultSet.getString("name"));
                menuItem.setCategory(resultSet.getString("category"));
                menuItem.setPrice(resultSet.getDouble("price"));
                menuItems.add(menuItem);
            }
        }
        return menuItems;
    }
}