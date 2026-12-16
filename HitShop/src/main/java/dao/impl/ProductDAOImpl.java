package dao.impl;

import dao.DbConnection;
import dao.ProductDAO;
import model.Book;
import model.Cake;
import model.GeneralProduct;
import model.Product;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;

public class ProductDAOImpl implements ProductDAO {
    @Override
    public void addProduct(Product product) throws SQLException {
        String sql = "INSERT INTO products (id, name, price, stock, type, author, brand) VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = DbConnection.open();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, product.getId());
            ps.setString(2, product.getName());
            ps.setDouble(3, product.getPrice());
            ps.setInt(4, product.getStock());

            if (product instanceof Book book) {
                ps.setString(5, "BOOK");
                ps.setString(6, book.getAuthor());
                ps.setNull(7, Types.VARCHAR);
            } else if (product instanceof Cake cake) {
                ps.setString(5, "CAKE");
                ps.setNull(6, Types.VARCHAR);
                ps.setString(7, cake.getBrand());
            } else {
                ps.setString(5, "GENERAL");
                ps.setNull(6, Types.VARCHAR);
                ps.setNull(7, Types.VARCHAR);
            }

            int rowsAffected = ps.executeUpdate();
            if (rowsAffected == 0) {
                throw new SQLException("Thêm sản phẩm thất bại.");
            }
        }
    }

    @Override
    public Product findById(String id) throws SQLException {
        String sql = "SELECT id, name, price, stock, type, author, brand FROM products WHERE id = ?";
        try (Connection conn = DbConnection.open();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapRowToProduct(rs);
                }
            }
        }
        return null;
    }

    @Override
    public List<Product> findAll() throws SQLException {
        List<Product> list = new ArrayList<>();
        String sql = "SELECT id, name, price, stock, type, author, brand FROM products ORDER BY id ASC";
        try (Connection conn = DbConnection.open();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                list.add(mapRowToProduct(rs));
            }
        }
        return list;
    }

    private Product mapRowToProduct(ResultSet rs) throws SQLException {
        String id = rs.getString("id");
        String name = rs.getString("name");
        double price = rs.getDouble("price");
        int stock = rs.getInt("stock");
        String type = rs.getString("type");

        return switch (type) {
            case "BOOK" -> new Book(id, name, price, stock, rs.getString("author"));
            case "CAKE" -> new Cake(id, name, price, stock, rs.getString("brand"));
            default -> new GeneralProduct(id, name, price, stock);
        };
    }
}
