import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Employee> employees = new ArrayList<>();

        employees.add(new Employee("NV01", "Nguyễn Văn A", 8000000));
        employees.add(new Developer("DV01", "Trần Văn B", 12000000, 10));
        employees.add(new SalesEmployee("SL01", "Lê Thị C", 10000000, 50000000));

        for (Employee emp : employees) {
            System.out.println("Nhân viên: " + emp.getName() + " — Thu nhập: " + emp.getMonthlyIncome() + " VNĐ");
        }
    }
}