import java.util.ArrayList;
import java.util.List;

public class ProductServiceImpl implements ProductService {
    private final List<Product> products = new ArrayList<>();

    @Override
    public void addProduct(Product product) {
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
        products.add(product);
    }

    @Override
    public Product findById(String id) {
        if (id == null || id.trim().isEmpty()) {
            throw new IllegalArgumentException("ID sản phẩm không được để trống.");
        }
        for (Product product : products) {
            if (product.getId().equalsIgnoreCase(id.trim())) {
                return product;
            }
        }
        throw new IllegalArgumentException("Không tìm thấy sản phẩm.");
    }

    @Override
    public void printProducts() {
        if (products.isEmpty()) {
            System.out.println("Danh sách sản phẩm đang trống.");
            return;
        }
        for (Product product : products) {
            System.out.println(product);
        }
    }
}