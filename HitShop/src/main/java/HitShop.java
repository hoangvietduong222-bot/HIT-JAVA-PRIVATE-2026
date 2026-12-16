import controller.OrderController;
import controller.PaymentController;
import controller.ProductController;
import dto.CustomerDTO;
import dto.OrderDTO;
import dto.ProductDTO;

import java.util.Scanner;

public class HitShop {
    public static final OrderController orderController = new OrderController();
    public static final ProductController productController = new ProductController();
    public static final PaymentController paymentController = new PaymentController();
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

            CustomerDTO customerDTO = inputCustomerDTO("Nhập mã khách hàng: ", "Nhập tên khách hàng: ", "Nhập số điện thoại khách hàng: ");
            ProductDTO productDTO = inputProductDTO("Chọn loại sản phẩm", "Nhập ID sản phẩm: ", "Nhập tên sản phẩm: ", "Nhập giá sản phẩm: ", "Nhập số lượng tồn kho: ");

            System.out.print("Nhập số lượng mua: ");
            int quantity = Integer.parseInt(sc.nextLine().trim());

            OrderDTO orderDTO = new OrderDTO(orderId, customerDTO, productDTO, quantity);
            System.out.println(orderController.addOrder(orderDTO));
        } catch (NumberFormatException e) {
            System.out.println("Dữ liệu nhập phải là số hợp lệ.");
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }

    // 2. Xem danh sách đơn hàng
    private static void viewOrders() {
        System.out.println(orderController.getOrderList());
    }

    // 3. Sửa đơn hàng theo ID
    private static void updateOrder() {
        try {
            System.out.print("Nhập mã đơn hàng cần sửa: ");
            String updateId = sc.nextLine().trim();

            System.out.println("=== Chọn thông tin cần sửa ===");
            System.out.println("1. Sửa mã đơn hàng");
            System.out.println("2. Sửa khách hàng");
            System.out.println("3. Sửa sản phẩm");
            System.out.println("4. Sửa số lượng mua");
            System.out.print("Lựa chọn của bạn: ");
            int opt = Integer.parseInt(sc.nextLine().trim());

            String result = switch (opt) {
                case 1 -> {
                    System.out.print("Nhập mã đơn hàng mới: ");
                    String newId = sc.nextLine().trim();
                    yield orderController.updateOrderId(updateId, newId);
                }
                case 2 -> {
                    CustomerDTO customerDTO = inputCustomerDTO("Nhập mã khách hàng mới: ", "Nhập tên khách hàng mới: ", "Nhập số điện thoại mới: ");
                    yield orderController.updateOrderCustomer(updateId, customerDTO);
                }
                case 3 -> {
                    ProductDTO productDTO = inputProductDTO("Chọn loại sản phẩm mới", "Nhập ID sản phẩm mới: ", "Nhập tên sản phẩm mới: ", "Nhập giá sản phẩm mới: ", "Nhập tồn kho mới: ");
                    yield orderController.updateOrderProduct(updateId, productDTO);
                }
                case 4 -> {
                    System.out.print("Nhập số lượng mua mới: ");
                    int newQty = Integer.parseInt(sc.nextLine().trim());
                    yield orderController.updateOrderQuantity(updateId, newQty);
                }
                default -> "Lựa chọn sửa không hợp lệ.";
            };
            System.out.println(result);
        } catch (NumberFormatException e) {
            System.out.println("Dữ liệu nhập phải là số hợp lệ.");
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }

    // 4. Xóa đơn hàng theo ID
    private static void deleteOrder() {
        System.out.print("Nhập mã đơn hàng cần xóa: ");
        String deleteId = sc.nextLine().trim();
        System.out.println(orderController.deleteOrder(deleteId));
    }

    // 5. Kiểm tra sản phẩm có đắt không
    private static void checkExpensive() {
        System.out.print("Nhập ID sản phẩm cần kiểm tra: ");
        String productId = sc.nextLine().trim();
        System.out.println(productController.checkExpensive(productId));
    }

    // 6. Thanh toán đơn hàng
    private static void payOrder() {
        try {
            System.out.print("Nhập ID đơn hàng cần thanh toán: ");
            String orderId = sc.nextLine().trim();

            System.out.println("=== Chọn hình thức thanh toán ===");
            System.out.println("1. MoMo");
            System.out.println("2. HITBank");
            System.out.print("Lựa chọn của bạn: ");

            int method = Integer.parseInt(sc.nextLine().trim());
            System.out.println(paymentController.pay(orderId, method));
        } catch (NumberFormatException e) {
            System.out.println("Lựa chọn thanh toán phải là số nguyên.");
        }
    }

    // 7. Lưu danh sách đơn hàng ra file
    private static void saveOrders() {
        System.out.println(orderController.saveOrders());
    }

    // 8. Đọc danh sách đơn hàng từ file
    private static void readOrders() {
        System.out.println(orderController.readOrders());
    }

    private static CustomerDTO inputCustomerDTO(String idPrompt, String namePrompt, String phonePrompt) {
        System.out.print(idPrompt);
        String customerId = sc.nextLine().trim();
        System.out.print(namePrompt);
        String customerName = sc.nextLine().trim();
        System.out.print(phonePrompt);
        String customerPhone = sc.nextLine().trim();
        return new CustomerDTO(customerId, customerName, customerPhone);
    }

    private static ProductDTO inputProductDTO(String title, String idPrompt, String namePrompt, String pricePrompt, String stockPrompt) {
        System.out.println("=== " + title + " ===");
        System.out.println("1. Product - Sản phẩm thông thường");
        System.out.println("2. Book - Sách");
        System.out.println("3. Cake - Bánh");
        System.out.print("Lựa chọn của bạn: ");

        int typeOpt = Integer.parseInt(sc.nextLine().trim());
        if (typeOpt < 1 || typeOpt > 3) {
            throw new IllegalArgumentException("Loại sản phẩm không hợp lệ!");
        }

        System.out.print(idPrompt);
        String productId = sc.nextLine().trim();
        System.out.print(namePrompt);
        String productName = sc.nextLine().trim();
        System.out.print(pricePrompt);
        double price = Double.parseDouble(sc.nextLine().trim());
        System.out.print(stockPrompt);
        int stock = Integer.parseInt(sc.nextLine().trim());

        if (typeOpt == 1) {
            return new ProductDTO("GENERAL", productId, productName, price, stock, null, null);
        } else if (typeOpt == 2) {
            System.out.print("Nhập tên tác giả: ");
            String author = sc.nextLine().trim();
            return new ProductDTO("BOOK", productId, productName, price, stock, author, null);
        } else {
            System.out.print("Nhập thương hiệu bánh: ");
            String brand = sc.nextLine().trim();
            return new ProductDTO("CAKE", productId, productName, price, stock, null, brand);
        }
    }
}
