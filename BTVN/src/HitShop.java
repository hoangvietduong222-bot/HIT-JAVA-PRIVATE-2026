package main.java;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.List;
import java.util.Scanner;

public class HitShop {
    private static final ProductService productService = new ProductServiceImpl();
    private static final OrderService orderService = new OrderServiceImpl();
    private static final OrderFileStore orderFileStore = new OrderFileStore("orders.txt");

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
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
                case 1:
                    handleAddOrder(sc);
                    break;
                case 2:
                    orderService.printOrders();
                    break;
                case 3:
                    handleUpdateOrder(sc);
                    break;
                case 4:
                    handleDeleteOrder(sc);
                    break;
                case 5:
                    handleCheckExpensive(sc);
                    break;
                case 6:
                    handlePayment(sc);
                    break;
                case 7:
                    handleSaveOrdersToFile();
                    break;
                case 8:
                    handleReadOrdersFromFile();
                    break;
                case 0:
                    System.out.println("Thoát chương trình.");
                    break;
                default:
                    System.out.println("Lựa chọn không hợp lệ.");
                    break;
            }
        } while (choice != 0);

        sc.close();
    }

    // 1. Thêm đơn hàng
    private static void handleAddOrder(Scanner sc) {
        try {
            System.out.print("Nhập mã đơn hàng: ");
            String orderId = sc.nextLine().trim();

            System.out.print("Nhập mã khách hàng: ");
            String customerId = sc.nextLine().trim();
            System.out.print("Nhập tên khách hàng: ");
            String customerName = sc.nextLine().trim();
            System.out.print("Nhập số điện thoại khách hàng: ");
            String customerPhone = sc.nextLine().trim();
            Customer customer = new Customer(customerId, customerName, customerPhone);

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

            Product product;
            if (type == 1) {
                product = new GeneralProduct(productId, productName, price, stock);
            } else if (type == 2) {
                System.out.print("Nhập tên tác giả: ");
                String author = sc.nextLine().trim();
                product = new Book(productId, productName, price, stock, author);
            } else {
                System.out.print("Nhập thương hiệu bánh: ");
                String brand = sc.nextLine().trim();
                product = new Cake(productId, productName, price, stock, brand);
            }

            System.out.print("Nhập số lượng mua: ");
            int quantity = Integer.parseInt(sc.nextLine().trim());

            Order order = new Order(orderId, customer, product, quantity);

            // Kiểm tra và lưu qua Service (sẽ ném exception nếu dữ liệu sai)
            productService.addProduct(product);
            orderService.addOrder(order);
            System.out.println("Thêm đơn hàng thành công!");
        } catch (NumberFormatException e) {
            System.out.println("Dữ liệu nhập phải là số hợp lệ.");
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }

    // 3. Sửa đơn hàng theo ID
    private static void handleUpdateOrder(Scanner sc) {
        try {
            System.out.print("Nhập mã đơn hàng cần sửa: ");
            String updateId = sc.nextLine().trim();
            orderService.updateOrder(updateId);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }

    // 4. Xóa đơn hàng theo ID
    private static void handleDeleteOrder(Scanner sc) {
        try {
            System.out.print("Nhập mã đơn hàng cần xóa: ");
            String deleteId = sc.nextLine().trim();
            orderService.deleteOrder(deleteId);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }

    // 5. Kiểm tra sản phẩm có đắt không
    private static void handleCheckExpensive(Scanner sc) {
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
        }
    }

    // 6. Thanh toán đơn hàng qua Interface PaymentService
    private static void handlePayment(Scanner sc) {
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

    // 7. Lưu danh sách đơn hàng ra file thông qua OrderFileStore
    private static void handleSaveOrdersToFile() {
        try {
            orderFileStore.writeOrders(orderService.getOrders());
            System.out.println("Lưu danh sách đơn hàng thành công.");
        } catch (IOException e) {
            System.out.println("Không thể ghi file.");
        }
    }

    // 8. Đọc danh sách đơn hàng từ file thông qua OrderFileStore
    private static void handleReadOrdersFromFile() {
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