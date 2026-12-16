package service.impl;

import dao.CustomerDAO;
import dao.OrderDAO;
import dao.OrderFileStore;
import dao.ProductDAO;
import dao.impl.CustomerDAOImpl;
import dao.impl.OrderDAOImpl;
import dao.impl.ProductDAOImpl;
import dto.CustomerDTO;
import dto.OrderDTO;
import dto.ProductDTO;
import model.Book;
import model.Cake;
import model.Customer;
import model.GeneralProduct;
import model.Order;
import model.Product;
import service.OrderService;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

public class OrderServiceImpl implements OrderService {
    private final OrderDAO orderDAO = new OrderDAOImpl();
    private final CustomerDAO customerDAO = new CustomerDAOImpl();
    private final ProductDAO productDAO = new ProductDAOImpl();
    private final OrderFileStore orderFileStore = new OrderFileStore("orders.txt");

    @Override
    public void addOrder(OrderDTO orderDTO) throws SQLException {
        if (orderDTO == null) {
            throw new IllegalArgumentException("Đơn hàng không hợp lệ.");
        }
        String orderId = requireNonBlank(orderDTO.getId(), "Mã đơn hàng không được để trống.");

        if (orderDAO.findById(orderId) != null) {
            throw new IllegalArgumentException("Mã đơn hàng đã tồn tại!");
        }

        CustomerDTO customerDTO = orderDTO.getCustomer();
        if (customerDTO == null) {
            throw new IllegalArgumentException("Thông tin khách hàng không hợp lệ.");
        }
        String customerId = requireNonBlank(customerDTO.getId(), "Thông tin khách hàng không được để trống.");
        Customer existingCustomer = customerDAO.findById(customerId);
        boolean isNewCustomer = (existingCustomer == null);
        Customer customer = isNewCustomer ? createCustomerFromDTO(customerDTO) : existingCustomer;

        ProductDTO productDTO = orderDTO.getProduct();
        if (productDTO == null) {
            throw new IllegalArgumentException("Thông tin sản phẩm không hợp lệ.");
        }
        String productId = requireNonBlank(productDTO.getId(), "ID sản phẩm không được để trống.");
        Product existingProduct = productDAO.findById(productId);
        boolean isNewProduct = (existingProduct == null);
        Product product = isNewProduct ? createProductFromDTO(productDTO) : existingProduct;

        int quantity = orderDTO.getQuantity();
        if (quantity <= 0) {
            throw new IllegalArgumentException("Số lượng mua phải lớn hơn 0.");
        }
        if (quantity > product.getStock()) {
            throw new IllegalArgumentException("Số lượng mua vượt quá tồn kho.");
        }

        Order order = new Order(orderId, customer, product, quantity);

        if (isNewCustomer) {
            customerDAO.addCustomer(customer);
        }
        if (isNewProduct) {
            productDAO.addProduct(product);
        }
        orderDAO.addOrder(order);
    }

    @Override
    public List<Order> getOrders() throws SQLException {
        return orderDAO.findAll();
    }

    @Override
    public void updateOrderId(String id, String newId) throws SQLException {
        String currentId = requireNonBlank(id, "Mã đơn hàng không được để trống.");
        String trimmedNewId = requireNonBlank(newId, "Mã đơn hàng mới không được để trống.");

        Order order = findExistingOrder(currentId);
        if (!trimmedNewId.equals(currentId) && orderDAO.findById(trimmedNewId) != null) {
            throw new IllegalArgumentException("Mã đơn hàng đã tồn tại!");
        }

        order.setId(trimmedNewId);
        if (!orderDAO.updateOrder(currentId, order)) {
            throw new IllegalArgumentException("Không tìm thấy đơn hàng!");
        }
    }

    @Override
    public void updateOrderCustomer(String id, CustomerDTO customerDTO) throws SQLException {
        String currentId = requireNonBlank(id, "Mã đơn hàng không được để trống.");
        Order order = findExistingOrder(currentId);

        if (customerDTO == null) {
            throw new IllegalArgumentException("Thông tin khách hàng không hợp lệ.");
        }
        String customerId = requireNonBlank(customerDTO.getId(), "Thông tin khách hàng không được để trống.");
        Customer existingCustomer = customerDAO.findById(customerId);
        Customer customer;
        if (existingCustomer != null) {
            customer = existingCustomer;
        } else {
            customer = createCustomerFromDTO(customerDTO);
            customerDAO.addCustomer(customer);
        }

        order.setCustomer(customer);
        if (!orderDAO.updateOrder(currentId, order)) {
            throw new IllegalArgumentException("Không tìm thấy đơn hàng!");
        }
    }

    @Override
    public void updateOrderProduct(String id, ProductDTO productDTO) throws SQLException {
        String currentId = requireNonBlank(id, "Mã đơn hàng không được để trống.");
        Order order = findExistingOrder(currentId);

        if (productDTO == null) {
            throw new IllegalArgumentException("Thông tin sản phẩm không hợp lệ.");
        }
        String productId = requireNonBlank(productDTO.getId(), "ID sản phẩm không được để trống.");
        Product existingProduct = productDAO.findById(productId);
        boolean isNewProduct = (existingProduct == null);
        Product product = isNewProduct ? createProductFromDTO(productDTO) : existingProduct;

        if (order.getQuantity() > product.getStock()) {
            throw new IllegalArgumentException("Số lượng mua vượt quá tồn kho.");
        }

        if (isNewProduct) {
            productDAO.addProduct(product);
        }
        order.setProduct(product);
        if (!orderDAO.updateOrder(currentId, order)) {
            throw new IllegalArgumentException("Không tìm thấy đơn hàng!");
        }
    }

    @Override
    public void updateOrderQuantity(String id, int quantity) throws SQLException {
        String currentId = requireNonBlank(id, "Mã đơn hàng không được để trống.");
        Order order = findExistingOrder(currentId);

        if (quantity <= 0) {
            throw new IllegalArgumentException("Số lượng mua phải lớn hơn 0.");
        }
        if (quantity > order.getProduct().getStock()) {
            throw new IllegalArgumentException("Số lượng mua vượt quá tồn kho.");
        }

        order.setQuantity(quantity);
        if (!orderDAO.updateOrder(currentId, order)) {
            throw new IllegalArgumentException("Không tìm thấy đơn hàng!");
        }
    }

    @Override
    public void deleteOrder(String id) throws SQLException {
        String currentId = requireNonBlank(id, "Mã đơn hàng không được để trống.");
        if (!orderDAO.deleteOrder(currentId)) {
            throw new IllegalArgumentException("Không tìm thấy đơn hàng!");
        }
    }

    @Override
    public void saveOrdersToFile() throws SQLException, IOException {
        List<Order> orders = orderDAO.findAll();
        orderFileStore.writeOrders(orders);
    }

    @Override
    public List<String> readOrdersFromFile() throws IOException {
        return orderFileStore.readOrders();
    }

    private Order findExistingOrder(String id) throws SQLException {
        Order order = orderDAO.findById(id);
        if (order == null) {
            throw new IllegalArgumentException("Không tìm thấy đơn hàng!");
        }
        return order;
    }

    private Customer createCustomerFromDTO(CustomerDTO dto) {
        String id = requireNonBlank(dto.getId(), "Thông tin khách hàng không được để trống.");
        String name = requireNonBlank(dto.getName(), "Thông tin khách hàng không được để trống.");
        String phone = requireNonBlank(dto.getPhone(), "Thông tin khách hàng không được để trống.");
        return new Customer(id, name, phone);
    }

    private Product createProductFromDTO(ProductDTO dto) {
        String id = requireNonBlank(dto.getId(), "ID sản phẩm không được để trống.");
        String name = requireNonBlank(dto.getName(), "Tên sản phẩm không được để trống.");
        double price = dto.getPrice();
        if (price <= 0) {
            throw new IllegalArgumentException("Giá sản phẩm phải lớn hơn 0.");
        }
        int stock = dto.getStock();
        if (stock < 0) {
            throw new IllegalArgumentException("Số lượng tồn kho không được âm.");
        }

        String type = dto.getType();
        if (type == null) {
            throw new IllegalArgumentException("Loại sản phẩm không hợp lệ!");
        }
        return switch (type.trim().toUpperCase()) {
            case "GENERAL" -> new GeneralProduct(id, name, price, stock);
            case "BOOK" -> {
                String author = requireNonBlank(dto.getAuthor(), "Tên tác giả không được để trống.");
                yield new Book(id, name, price, stock, author);
            }
            case "CAKE" -> {
                String brand = requireNonBlank(dto.getBrand(), "Thương hiệu bánh không được để trống.");
                yield new Cake(id, name, price, stock, brand);
            }
            default -> throw new IllegalArgumentException("Loại sản phẩm không hợp lệ!");
        };
    }

    private String requireNonBlank(String value, String message) {
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException(message);
        }
        return value.trim();
    }
}
