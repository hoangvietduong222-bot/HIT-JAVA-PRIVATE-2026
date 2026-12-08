import java.sql.SQLException;
import java.util.List;

public class ProductServiceImpl implements ProductService {
    private final ProductDAO productDAO = new ProductDAO();

    @Override
    public void addProduct(Product product) throws SQLException {
        if (product == null) {
            throw new IllegalArgumentException("Sản phẩm không được rỗng.");
        }
        if (product.getId() == null || product.getId().trim().isEmpty()) {
            throw new IllegalArgumentException("ID sản phẩm không được để trống.");
        }
        if (product.getName() == null || product.getName().trim().isEmpty()) {
            throw new IllegalArgumentException("Tên sản phẩm không được để trống.");
        }
        if (product.getPrice() <= 0) {
            throw new IllegalArgumentException("Giá sản phẩm phải lớn hơn 0.");
        }
        if (product.getStock() < 0) {
            throw new IllegalArgumentException("Số lượng tồn kho không được âm.");
        }
        if (product instanceof Book book && (book.getAuthor() == null || book.getAuthor().trim().isEmpty())) {
            throw new IllegalArgumentException("Tên tác giả không được để trống.");
        }
        if (product instanceof Cake cake && (cake.getBrand() == null || cake.getBrand().trim().isEmpty())) {
            throw new IllegalArgumentException("Thương hiệu bánh không được để trống.");
        }
        productDAO.addProduct(product);
    }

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
    public void printProducts() throws SQLException {
        List<Product> products = productDAO.findAll();
        if (products.isEmpty()) {
            System.out.println("Danh sách sản phẩm đang trống.");
            return;
        }
        for (Product product : products) {
            System.out.println(product);
        }
    }
}