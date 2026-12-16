package dao.impl;

import dao.CustomerDAO;
import dao.DbConnection;
import dao.OrderDAO;
import dao.ProductDAO;
import model.Customer;
import model.Order;
import model.Product;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class OrderDAOImpl implements OrderDAO {
    private final CustomerDAO customerDAO = new CustomerDAOImpl();
    private final ProductDAO productDAO = new ProductDAOImpl();

    @Override
    public void addOrder(Order order) throws SQLException {
        String sql = "INSERT INTO orders (id, customer_id, product_id, quantity) VALUES (?, ?, ?, ?)";
        try (Connection conn = DbConnection.open();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, order.getId());
            ps.setString(2, order.getCustomer().getId());
            ps.setString(3, order.getProduct().getId());
            ps.setInt(4, order.getQuantity());
            int rowsAffected = ps.executeUpdate();
            if (rowsAffected == 0) {
                throw new SQLException("Thêm đơn hàng thất bại.");
            }
        }
    }

    @Override
    public Order findById(String id) throws SQLException {
        String sql = "SELECT id, customer_id, product_id, quantity FROM orders WHERE id = ?";
        try (Connection conn = DbConnection.open();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapRowToOrder(rs);
                }
            }
        }
        return null;
    }

    @Override
    public List<Order> findAll() throws SQLException {
        List<Order> list = new ArrayList<>();
        String sql = "SELECT id, customer_id, product_id, quantity FROM orders ORDER BY id ASC";
        try (Connection conn = DbConnection.open();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                list.add(mapRowToOrder(rs));
            }
        }
        return list;
    }

    @Override
    public boolean updateOrder(String oldId, Order order) throws SQLException {
        String sql = "UPDATE orders SET id = ?, customer_id = ?, product_id = ?, quantity = ? WHERE id = ?";
        try (Connection conn = DbConnection.open();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, order.getId());
            ps.setString(2, order.getCustomer().getId());
            ps.setString(3, order.getProduct().getId());
            ps.setInt(4, order.getQuantity());
            ps.setString(5, oldId);
            return ps.executeUpdate() > 0;
        }
    }

    @Override
    public boolean deleteOrder(String id) throws SQLException {
        String sql = "DELETE FROM orders WHERE id = ?";
        try (Connection conn = DbConnection.open();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, id);
            return ps.executeUpdate() > 0;
        }
    }

    private Order mapRowToOrder(ResultSet rs) throws SQLException {
        String orderId = rs.getString("id");
        String customerId = rs.getString("customer_id");
        String productId = rs.getString("product_id");
        int quantity = rs.getInt("quantity");

        Customer customer = customerDAO.findById(customerId);
        Product product = productDAO.findById(productId);
        return new Order(orderId, customer, product, quantity);
    }
}
