package service.impl;

import dao.ProductDAO;
import dao.impl.ProductDAOImpl;
import model.Product;
import service.ProductService;

import java.sql.SQLException;
import java.util.List;

public class ProductServiceImpl implements ProductService {
    private final ProductDAO productDAO = new ProductDAOImpl();

    @Override
    public Product findById(String id) throws SQLException {
        if (id == null || id.trim().isEmpty()) {
            throw new IllegalArgumentException("ID sản phẩm không được để trống.");
        }
        Product product = productDAO.findById(id.trim());
        if (product == null) {
            throw new IllegalArgumentException("Không tìm thấy sản phẩm!");
        }
        return product;
    }

    @Override
    public List<Product> getProducts() throws SQLException {
        return productDAO.findAll();
    }
}
