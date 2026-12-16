package dao;

import model.Product;

import java.sql.SQLException;
import java.util.List;

public interface ProductDAO {
    void addProduct(Product product) throws SQLException;
    Product findById(String id) throws SQLException;
    List<Product> findAll() throws SQLException;
}
