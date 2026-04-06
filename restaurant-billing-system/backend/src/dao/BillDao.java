package dao;

import model.Bill;
import util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class BillDao {

    private Connection connection;

    public BillDao() {
        connection = DBConnection.getConnection();
    }

    public void saveBill(Bill bill) {
        String query = "INSERT INTO bills (total_amount, date) VALUES (?, ?)";
        try (PreparedStatement preparedStatement = connection.prepareStatement(query)) {
            preparedStatement.setDouble(1, bill.getTotalAmount());
            preparedStatement.setDate(2, new java.sql.Date(bill.getDate().getTime()));
            preparedStatement.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public Bill getBillById(int billId) {
        Bill bill = null;
        String query = "SELECT * FROM bills WHERE bill_id = ?";
        try (PreparedStatement preparedStatement = connection.prepareStatement(query)) {
            preparedStatement.setInt(1, billId);
            ResultSet resultSet = preparedStatement.executeQuery();
            if (resultSet.next()) {
                bill = new Bill();
                bill.setBillId(resultSet.getInt("bill_id"));
                bill.setTotalAmount(resultSet.getDouble("total_amount"));
                bill.setDate(resultSet.getDate("date"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return bill;
    }
}