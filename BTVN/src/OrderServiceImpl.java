import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class OrderServiceImpl implements OrderService {
    private final List<Order> orders = new ArrayList<>();
    private final Scanner sc = new Scanner(System.in);

    @Override
    public void addOrder(Order order) {
        orders.add(order);
    }

    @Override
    public void printOrders() {
        if (orders.isEmpty()) {
            System.out.println("Danh sách đơn hàng đang trống.");
            return;
        }
        for (Order order : orders) {
            System.out.println(order);
        }
    }

    @Override
    public void updateOrder(String id) {
        for (Order order : orders) {
            if (order.getId().equalsIgnoreCase(id)) {
                System.out.print("Nhập số lượng mua mới: ");
                int newQuantity = Integer.parseInt(sc.nextLine().trim());
                order.setQuantity(newQuantity);
                System.out.println("Cập nhật đơn hàng thành công!");
                return;
            }
        }
        System.out.println("Không tìm thấy đơn hàng.");
    }

    @Override
    public void deleteOrder(String id) {
        for (int i = 0; i < orders.size(); i++) {
            if (orders.get(i).getId().equalsIgnoreCase(id)) {
                orders.remove(i);
                System.out.println("Xóa đơn hàng thành công!");
                return;
            }
        }
        System.out.println("Không tìm thấy đơn hàng.");
    }
}