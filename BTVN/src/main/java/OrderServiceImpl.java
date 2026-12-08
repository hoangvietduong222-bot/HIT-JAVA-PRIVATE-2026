import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class OrderServiceImpl implements OrderService {
    private final List<Order> orders = new ArrayList<>();
    private final Scanner sc = new Scanner(System.in);

    @Override
    public void addOrder(Order order) {
        if (order == null) {
            throw new IllegalArgumentException("Đơn hàng không hợp lệ.");
        }
        if (order.getId() == null || order.getId().trim().isEmpty()) {
            throw new IllegalArgumentException("Mã đơn hàng không được để trống.");
        }
        if (order.getCustomer() == null || order.getCustomer().getId().trim().isEmpty()) {
            throw new IllegalArgumentException("Thông tin khách hàng không hợp lệ.");
        }
        if (order.getQuantity() <= 0) {
            throw new IllegalArgumentException("Số lượng mua phải lớn hơn 0.");
        }
        if (order.getQuantity() > order.getProduct().getStock()) {
            throw new IllegalArgumentException("Số lượng mua vượt quá tồn kho.");
        }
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
        if (id == null || id.trim().isEmpty()) {
            throw new IllegalArgumentException("Mã đơn hàng không được để trống.");
        }

        Order targetOrder = null;
        for (Order order : orders) {
            if (order.getId().equalsIgnoreCase(id.trim())) {
                targetOrder = order;
                break;
            }
        }

        if (targetOrder == null) {
            throw new IllegalArgumentException("Không tìm thấy đơn hàng.");
        }

        System.out.print("Nhập số lượng mua mới: ");
        int newQuantity;
        try {
            newQuantity = Integer.parseInt(sc.nextLine().trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Số lượng mới phải là số nguyên.");
        }

        if (newQuantity <= 0) {
            throw new IllegalArgumentException("Số lượng mua phải lớn hơn 0.");
        }
        if (newQuantity > targetOrder.getProduct().getStock()) {
            throw new IllegalArgumentException("Số lượng mua vượt quá tồn kho.");
        }

        targetOrder.setQuantity(newQuantity);
        System.out.println("Cập nhật đơn hàng thành công!");
    }

    @Override
    public void deleteOrder(String id) {
        if (id == null || id.trim().isEmpty()) {
            throw new IllegalArgumentException("Mã đơn hàng không được để trống.");
        }

        for (int i = 0; i < orders.size(); i++) {
            if (orders.get(i).getId().equalsIgnoreCase(id.trim())) {
                orders.remove(i);
                System.out.println("Xóa đơn hàng thành công!");
                return;
            }
        }

        throw new IllegalArgumentException("Không tìm thấy đơn hàng.");
    }

    @Override
    public List<Order> getOrders() {
        return orders;
    }
}