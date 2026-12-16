import java.util.Scanner;
import java.util.List;
import java.util.ArrayList;

public class Main {
    static final List<String> names = new ArrayList<>();
    static final List<Double> prices = new ArrayList<>();
    static final List<Integer> quantities = new ArrayList<>();

    static void printMenu() {
        System.out.println("=== QUẢN LÝ GIỎ HÀNG ===");
        System.out.println("1. Thêm mặt hàng");
        System.out.println("2. Xóa mặt hàng");
        System.out.println("3. Xem giỏ");
        System.out.println("4. Xem tổng tiền");
        System.out.println("0. Thoát");
    }

    static void readAndAddItem(Scanner scanner) {
        System.out.print("Nhập tên mặt hàng: ");
        String name = scanner.nextLine().trim();

        // II. Kiểm tra điều kiện hợp lệ cơ bản
        if (name.isBlank()) {
            System.out.println("Tên mặt hàng không được để trống.");
            return;
        }

        System.out.print("Nhập giá: ");
        double price = scanner.nextDouble();
        System.out.print("Nhập số lượng: ");
        int quantity = scanner.nextInt();
        scanner.nextLine(); // Tiêu thụ dòng thừa

        if (price <= 0 || quantity <= 0) {
            System.out.println("Giá và số lượng phải lớn hơn 0.");
            return;
        }

        addItem(name, price, quantity);
        System.out.println("Đã thêm thành công!");
    }

    static void addItem(String name, double price, int quantity) {
        names.add(name);
        prices.add(price);
        quantities.add(quantity);
    }


    static void removeItem(int index) {
        if (index < 0 || index >= names.size()) {
            System.out.println("Không tìm thấy mặt hàng.");
            return;
        }

        names.remove(index);
        prices.remove(index);
        quantities.remove(index);
        System.out.print("Đã xoá thành công mặt hàng thứ: " + (index + 1));
    }

    static void readAndRemoveItem(Scanner scanner) {
        if (names.isEmpty()) {
            System.out.println("Giỏ hàng đang trống, không thể xóa.");
            return;
        }

        printItems();
        System.out.print("Nhập số thứ tự mặt hàng cần xóa: ");
        int displayNumber = scanner.nextInt();
        scanner.nextLine();

        int index = displayNumber - 1;
        removeItem(index);
    }

    static void printItems() {
        if (names.isEmpty()) {
            System.out.println("Giỏ hàng đang trống.");
            return;
        }

        for (int i = 0; i < names.size(); i++) {
            double lineTotal = prices.get(i) * quantities.get(i);
            System.out.printf("%d. %s | %.1f | SL: %d | Thành tiền: %.1f%n",
                    i + 1,
                    names.get(i),
                    prices.get(i),
                    quantities.get(i),
                    lineTotal);
        }
    }

    static double calculateTotal() {
        double total = 0;
        for (int i = 0; i < names.size(); i++) {
            total += prices.get(i) * quantities.get(i);
        }
        return total;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice = 0;

        addItem("Số tay", 2500, 3);
        addItem("Bút", 1000, 2);

        do {
            printMenu();
            System.out.print("NHẬP LỰA CHỌN CỦA BẠN: ");
            if (!sc.hasNextInt()) {
                System.out.println("Lựa chọn không hợp lệ.");
                sc.next();
                continue;
            }
            choice = sc.nextInt();
            sc.nextLine();
            switch (choice) {
                case 1 -> readAndAddItem(sc);
                case 2 -> readAndRemoveItem(sc);
                case 3 -> printItems();
                case 4 -> System.out.println("Tổng tiền: " + calculateTotal());
                case 0 -> System.out.println("Kết thúc.");
                default -> System.out.println("Lựa chọn không hợp lệ.");
            }
            System.out.println();
        } while (choice != 0);
        sc.close();
    }
}



