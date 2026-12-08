import java.io.FileNotFoundException;
import java.io.IOException;
import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

public class HitShop {
    public static final CustomerDAO customerDAO = new CustomerDAO();
    public static final ProductDAO productDAO = new ProductDAO();
    private static final ProductService productService = new ProductServiceImpl();
    private static final OrderService orderService = new OrderServiceImpl();
    private static final OrderFileStore orderFileStore = new OrderFileStore("orders.txt");
    private static final Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int choice;

        do {
            System.out.println("\n===== HITSHOP - QUẢN LÝ ĐƠN HÀNG =====");
            System.out.println("1. Thêm đơn hàng");
            System.out.println("2. Xem danh sách đơn hàng");
            System.out.println("3. Sửa đơn hàng theo ID");
            System.out.println("4. Xóa đơn hàng theo ID");
            System.out.println("5. Kiểm tra sản phẩm có đắt không");
            System.out.println("6. Thanh toán đơn hàng");
            System.out.println("7. Lưu danh sách đơn hàng ra file");
            System.out.println("8. Đọc danh sách đơn hàng từ file");
            System.out.println("0. Thoát");
            System.out.print("Chọn chức năng: ");

            try {
                choice = Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Lựa chọn phải là số nguyên.");
                choice = -1;
                continue;
            }

            switch (choice) {
                case 1 -> addOrder();
                case 2 -> viewOrders();
                case 3 -> updateOrder();
                case 4 -> deleteOrder();
                case 5 -> checkExpensive();
                case 6 -> payOrder();
                case 7 -> saveOrders();
                case 8 -> readOrders();
                case 0 -> System.out.println("Thoát chương trình.");
                default -> System.out.println("Lựa chọn không hợp lệ.");
            }
        } while (choice != 0);

        sc.close();
    }

    // 1. Thêm đơn hàng
    private static void addOrder() {
        try {
            System.out.print("Nhập mã đơn hàng: ");
            String orderId = sc.nextLine().trim();

            System.out.print("Nhập mã khách hàng: ");
            String customerId = sc.nextLine().trim();
            System.out.print("Nhập tên khách hàng: ");
            String customerName = sc.nextLine().trim();
            System.out.print("Nhập số điện thoại khách hàng: ");
            String customerPhone = sc.nextLine().trim();

            Customer existingCustomer = customerDAO.findById(customerId);
            Customer customer;
            boolean isNewCustomer = false;
            if (existingCustomer != null) {
                System.out.println("Khách hàng " + customerId + " đã tồn tại, sử dụng lại thông tin đã lưu.");
                customer = existingCustomer;
            } else {
                if (customerId.isEmpty() || customerName.isEmpty() || customerPhone.isEmpty()) {
                    throw new IllegalArgumentException("Thông tin khách hàng không được để trống.");
                }
                customer = new Customer(customerId, customerName, customerPhone);
                isNewCustomer = true;
            }

            System.out.println("=== Chọn loại sản phẩm ===");
            System.out.println("1. Product - Sản phẩm thông thường");
            System.out.println("2. Book - Sách");
            System.out.println("3. Cake - Bánh");
            System.out.print("Lựa chọn của bạn: ");

            int type = Integer.parseInt(sc.nextLine().trim());
            if (type < 1 || type > 3) {
                throw new IllegalArgumentException("Loại sản phẩm không hợp lệ!");
            }

            System.out.print("Nhập ID sản phẩm: ");
            String productId = sc.nextLine().trim();
            System.out.print("Nhập tên sản phẩm: ");
            String productName = sc.nextLine().trim();
            System.out.print("Nhập giá sản phẩm: ");
            double price = Double.parseDouble(sc.nextLine().trim());
            System.out.print("Nhập số lượng tồn kho: ");
            int stock = Integer.parseInt(sc.nextLine().trim());

            Product inputProduct;
            if (type == 1) {
                inputProduct = new GeneralProduct(productId, productName, price, stock);
            } else if (type == 2) {
                System.out.print("Nhập tên tác giả: ");
                String author = sc.nextLine().trim();
                inputProduct = new Book(productId, productName, price, stock, author);
            } else {
                System.out.print("Nhập thương hiệu bánh: ");
                String brand = sc.nextLine().trim();
                inputProduct = new Cake(productId, productName, price, stock, brand);
            }

            Product existingProduct = productDAO.findById(productId);
            Product product;
            boolean isNewProduct = false;
            if (existingProduct != null) {
                System.out.println("Sản phẩm " + productId + " đã tồn tại, sử dụng lại thông tin đã lưu.");
                product = existingProduct;
            } else {
                product = inputProduct;
                isNewProduct = true;
            }

            System.out.print("Nhập số lượng mua: ");
            int quantity = Integer.parseInt(sc.nextLine().trim());

            if (orderId.isEmpty()) {
                throw new IllegalArgumentException("Mã đơn hàng không được để trống.");
            }
            if (quantity <= 0) {
                throw new IllegalArgumentException("Số lượng mua phải lớn hơn 0.");
            }
            if (quantity > product.getStock()) {
                throw new IllegalArgumentException("Số lượng mua vượt quá tồn kho.");
            }

            Order order = new Order(orderId, customer, product, quantity);

            if (isNewProduct) {
                productService.addProduct(product);
            }
            if (isNewCustomer) {
                customerDAO.addCustomer(customer);
            }
            orderService.addOrder(order);
            System.out.println("Thêm đơn hàng thành công!");
        } catch (NumberFormatException e) {
            System.out.println("Dữ liệu nhập phải là số hợp lệ.");
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        } catch (SQLException e) {
            System.out.println("Lỗi cơ sở dữ liệu: " + e.getMessage());
        }
    }

    // 2. Xem danh sách đơn hàng
    private static void viewOrders() {
        try {
            orderService.printOrders();
        } catch (SQLException e) {
            System.out.println("Lỗi cơ sở dữ liệu: " + e.getMessage());
        }
    }

    // 3. Sửa đơn hàng theo ID
    private static void updateOrder() {
        try {
            System.out.print("Nhập mã đơn hàng cần sửa: ");
            String updateId = sc.nextLine().trim();
            orderService.updateOrder(updateId);
        } catch (NumberFormatException e) {
            System.out.println("Dữ liệu nhập phải là số hợp lệ.");
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        } catch (SQLException e) {
            System.out.println("Lỗi cơ sở dữ liệu: " + e.getMessage());
        }
    }

    // Được gọi từ OrderServiceImpl.updateOrder(id)
    public static void updateOrderDetails(Order orderUpdate) throws SQLException {
        System.out.println("=== Chọn thông tin cần sửa ===");
        System.out.println("1. Sửa mã đơn hàng");
        System.out.println("2. Sửa khách hàng");
        System.out.println("3. Sửa sản phẩm");
        System.out.println("4. Sửa số lượng mua");
        System.out.print("Lựa chọn của bạn: ");
        int opt = Integer.parseInt(sc.nextLine().trim());

        switch (opt) {
            case 1 -> {
                System.out.print("Nhập mã đơn hàng mới: ");
                String newId = sc.nextLine().trim();
                if (newId.isEmpty()) {
                    throw new IllegalArgumentException("Mã đơn hàng mới không được để trống.");
                }
                orderUpdate.setId(newId);
            }
            case 2 -> {
                System.out.print("Nhập mã khách hàng mới: ");
                String custId = sc.nextLine().trim();
                System.out.print("Nhập tên khách hàng mới: ");
                String custName = sc.nextLine().trim();
                System.out.print("Nhập số điện thoại mới: ");
                String custPhone = sc.nextLine().trim();

                Customer existingCustomer = customerDAO.findById(custId);
                if (existingCustomer != null) {
                    System.out.println("Khách hàng " + custId + " đã tồn tại, sử dụng lại thông tin đã lưu.");
                    orderUpdate.setCustomer(existingCustomer);
                } else {
                    if (custId.isEmpty() || custName.isEmpty() || custPhone.isEmpty()) {
                        throw new IllegalArgumentException("Thông tin khách hàng không được để trống.");
                    }
                    Customer newCustomer = new Customer(custId, custName, custPhone);
                    customerDAO.addCustomer(newCustomer);
                    orderUpdate.setCustomer(newCustomer);
                }
            }
            case 3 -> {
                System.out.println("=== Chọn loại sản phẩm mới ===");
                System.out.println("1. Product - Sản phẩm thông thường");
                System.out.println("2. Book - Sách");
                System.out.println("3. Cake - Bánh");
                System.out.print("Lựa chọn của bạn: ");
                int type = Integer.parseInt(sc.nextLine().trim());
                if (type < 1 || type > 3) {
                    throw new IllegalArgumentException("Loại sản phẩm không hợp lệ!");
                }

                System.out.print("Nhập ID sản phẩm mới: ");
                String prodId = sc.nextLine().trim();
                System.out.print("Nhập tên sản phẩm mới: ");
                String prodName = sc.nextLine().trim();
                System.out.print("Nhập giá sản phẩm mới: ");
                double price = Double.parseDouble(sc.nextLine().trim());
                System.out.print("Nhập tồn kho mới: ");
                int stock = Integer.parseInt(sc.nextLine().trim());

                Product inputProduct;
                if (type == 1) {
                    inputProduct = new GeneralProduct(prodId, prodName, price, stock);
                } else if (type == 2) {
                    System.out.print("Nhập tên tác giả: ");
                    String author = sc.nextLine().trim();
                    inputProduct = new Book(prodId, prodName, price, stock, author);
                } else {
                    System.out.print("Nhập thương hiệu bánh: ");
                    String brand = sc.nextLine().trim();
                    inputProduct = new Cake(prodId, prodName, price, stock, brand);
                }

                Product existingProduct = productDAO.findById(prodId);
                if (existingProduct != null) {
                    System.out.println("Sản phẩm " + prodId + " đã tồn tại, sử dụng lại thông tin đã lưu.");
                    if (orderUpdate.getQuantity() > existingProduct.getStock()) {
                        throw new IllegalArgumentException("Số lượng mua vượt quá tồn kho của sản phẩm này.");
                    }
                    orderUpdate.setProduct(existingProduct);
                } else {
                    if (orderUpdate.getQuantity() > inputProduct.getStock()) {
                        throw new IllegalArgumentException("Số lượng mua vượt quá tồn kho của sản phẩm mới.");
                    }
                    productService.addProduct(inputProduct);
                    orderUpdate.setProduct(inputProduct);
                }
            }
            case 4 -> {
                System.out.print("Nhập số lượng mua mới: ");
                int newQty = Integer.parseInt(sc.nextLine().trim());
                if (newQty <= 0) {
                    throw new IllegalArgumentException("Số lượng mua phải lớn hơn 0.");
                }
                if (newQty > orderUpdate.getProduct().getStock()) {
                    throw new IllegalArgumentException("Số lượng mua vượt quá tồn kho.");
                }
                orderUpdate.setQuantity(newQty);
            }
            default -> throw new IllegalArgumentException("Lựa chọn sửa không hợp lệ.");
        }
    }

    // 4. Xóa đơn hàng theo ID
    private static void deleteOrder() {
        try {
            System.out.print("Nhập mã đơn hàng cần xóa: ");
            String deleteId = sc.nextLine().trim();
            orderService.deleteOrder(deleteId);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        } catch (SQLException e) {
            System.out.println("Lỗi cơ sở dữ liệu: " + e.getMessage());
        }
    }

    // 5. Kiểm tra sản phẩm có đắt không
    private static void checkExpensive() {
        try {
            System.out.print("Nhập ID sản phẩm cần kiểm tra: ");
            String productId = sc.nextLine().trim();
            Product product = productService.findById(productId);
            if (product.isExpensive()) {
                System.out.println("Sản phẩm đắt.");
            } else {
                System.out.println("Sản phẩm không đắt.");
            }
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        } catch (SQLException e) {
            System.out.println("Lỗi cơ sở dữ liệu: " + e.getMessage());
        }
    }

    // 6. Thanh toán đơn hàng
    private static void payOrder() {
        try {
            System.out.print("Nhập ID đơn hàng cần thanh toán: ");
            String orderId = sc.nextLine().trim();
            if (orderId.isEmpty()) {
                throw new IllegalArgumentException("ID đơn hàng không được để trống.");
            }

            System.out.println("=== Chọn hình thức thanh toán ===");
            System.out.println("1. MoMo");
            System.out.println("2. HITBank");
            System.out.print("Lựa chọn của bạn: ");

            int method = Integer.parseInt(sc.nextLine().trim());
            PaymentService paymentService;
            if (method == 1) {
                paymentService = new MoMoPaymentService();
            } else if (method == 2) {
                paymentService = new BankPaymentService();
            } else {
                throw new IllegalArgumentException("Hình thức thanh toán không hợp lệ!");
            }

            paymentService.pay(orderId);
        } catch (NumberFormatException e) {
            System.out.println("Lựa chọn thanh toán phải là số nguyên.");
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }

    // 7. Lưu danh sách đơn hàng ra file
    private static void saveOrders() {
        try {
            // Lấy dữ liệu từ DB trước khi mở file để tránh làm mất file cũ nếu DB lỗi
            List<Order> orders = orderService.getOrders();
            orderFileStore.writeOrders(orders);
            System.out.println("Lưu danh sách đơn hàng thành công.");
        } catch (SQLException e) {
            System.out.println("Lỗi cơ sở dữ liệu, không thể lấy danh sách đơn hàng: " + e.getMessage());
        } catch (IOException e) {
            System.out.println("Không thể ghi file.");
        }
    }

    // 8. Đọc danh sách đơn hàng từ file
    private static void readOrders() {
        try {
            List<String> lines = orderFileStore.readOrders();
            if (lines.isEmpty()) {
                System.out.println("File orders.txt đang trống.");
                return;
            }
            for (String line : lines) {
                System.out.println(line);
            }
        } catch (FileNotFoundException e) {
            System.out.println("Không tìm thấy file orders.txt.");
        } catch (IOException e) {
            System.out.println("Không thể đọc file.");
        }
    }
}