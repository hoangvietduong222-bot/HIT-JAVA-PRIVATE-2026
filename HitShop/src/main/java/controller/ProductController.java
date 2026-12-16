package controller;

import model.Product;
import service.ProductService;
import service.impl.ProductServiceImpl;

import java.sql.SQLException;

public class ProductController {
    private final ProductService productService = new ProductServiceImpl();

    public String checkExpensive(String productId) {
        try {
            Product product = productService.findById(productId);
            return product.isExpensive() ? "Sản phẩm đắt" : "Sản phẩm không đắt";
        } catch (IllegalArgumentException e) {
            return e.getMessage();
        } catch (SQLException e) {
            return "Lỗi cơ sở dữ liệu: " + e.getMessage();
        }
    }
}
