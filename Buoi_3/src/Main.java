import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args){
    List<Student> sv = new ArrayList<>();
    Student a = new Student("SV01", "Khánh", "20", new Car("CAR01", "Lamborghini", "30A-12345"));
    Student b = new Student("SV02", "An", "19", new Car("CAR02", "Toyota", "30B-67890"));

        Scanner sc = new Scanner(System.in);

        System.out.print("Nhập mã sinh viên: ");
        String studentId = sc.nextLine();

        System.out.print("Nhập tên sinh viên: ");
        String name = sc.nextLine();

        System.out.print("Nhập tuổi sinh viên: ");
        String age = sc.nextLine();

        System.out.print("Nhập mã ô tô: ");
        String carId = sc.nextLine();

        System.out.print("Nhập hãng ô tô: ");
        String brand = sc.nextLine();

        System.out.print("Nhập biển số ô tô: ");
        String licensePlate = sc.nextLine();

        int choice;

        do {
            System.out.println("========== Menu ==========");
            printMenu();
            System.out.println("==========================");
            System.out.print("Chọn: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    addItem(sc);
                    break;
                case 2:
                    removeItem(sc);
                    break;
                case 3:
                    printItems();
                    break;
                case 4:
                    printDetails();
                    break;
                case 5:
                    searchItemByName(sc);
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

    static void printMenu() {
        System.out.println("1. Thêm sinh viên");
        System.out.println("2. Xóa sinh viên");
        System.out.println("3. Sửa sinh viên");
        System.out.println("4. Giới thiệu sinh viên tên Khánh");
        System.out.println("5. Tìm sinh viên có ô tô hãng Lamborghini");
        System.out.println("0. Thoát");
    }

    static void addDetail(Scanner sc) {
        System.out.print("Nhập mã sinh viên: ");
        String studentId = sc.nextLine();

        System.out.print("Nhập tên sinh viên: ");
        String name = sc.nextLine();

        System.out.print("Nhập tuổi sinh viên: ");
        String age = sc.nextLine();

        System.out.print("Nhập số lượng: ");
        int quantity = Integer.parseInt(sc.nextLine());

        addItem(name, price, quantity);
        printItems();
    }
}