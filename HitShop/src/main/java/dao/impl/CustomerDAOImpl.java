package dao.impl;

import dao.CustomerDAO;
import dao.DbConnection;
import model.Customer;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class CustomerDAOImpl implements CustomerDAO {
    @Override
    public void addCustomer(Customer customer) throws SQLException {
        String sql = "INSERT INTO customers (id, name, phone) VALUES (?, ?, ?)";
        try (Connection conn = DbConnection.open();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, customer.getId());
            ps.setString(2, customer.getName());
            ps.setString(3, customer.getPhone());
            int rowsAffected = ps.executeUpdate();
            if (rowsAffected == 0) {
                throw new SQLException("Thêm khách hàng thất bại.");
            }
        }
    }

    @Override
    public Customer findById(String id) throws SQLException {
        String sql = "SELECT id, name, phone FROM customers WHERE id = ?";
        try (Connection conn = DbConnection.open();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Customer(
                            rs.getString("id"),
                            rs.getString("name"),
                            rs.getString("phone")
                    );
                }
            }
        }
        return null;
    }
}
