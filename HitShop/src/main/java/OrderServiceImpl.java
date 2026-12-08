import java.sql.SQLException;
import java.util.List;

public class OrderServiceImpl implements OrderService {
    private final OrderDAO orderDAO = new OrderDAO();

    @Override
    public void addOrder(Order order) throws SQLException {
        if (order == null) {
            throw new IllegalArgumentException("Đơn hàng không hợp lệ.");
        }
        if (order.getId() == null || order.getId().trim().isEmpty()) {
            throw new IllegalArgumentException("Mã đơn hàng không được để trống.");
        }
        if (order.getCustomer() == null || order.getCustomer().getId() == null || order.getCustomer().getId().trim().isEmpty()) {
            throw new IllegalArgumentException("Thông tin khách hàng không hợp lệ.");
        }
        if (order.getProduct() == null || order.getProduct().getId() == null || order.getProduct().getId().trim().isEmpty()) {
            throw new IllegalArgumentException("Thông tin sản phẩm không hợp lệ.");
        }
        if (order.getQuantity() <= 0) {
            throw new IllegalArgumentException("Số lượng mua phải lớn hơn 0.");
        }
        if (order.getQuantity() > order.getProduct().getStock()) {
            throw new IllegalArgumentException("Số lượng mua vượt quá tồn kho.");
        }
        orderDAO.addOrder(order);
    }

    @Override
    public void printOrders() throws SQLException {
        List<Order> orders = orderDAO.findAll();
        if (orders.isEmpty()) {
            System.out.println("Danh sách đơn hàng đang trống.");
            return;
        }
        for (Order order : orders) {
            System.out.println(order);
        }
    }

    @Override
    public void updateOrder(String id) throws SQLException {
        if (id == null || id.trim().isEmpty()) {
            throw new IllegalArgumentException("Mã đơn hàng không được để trống.");
        }
        Order order = orderDAO.findById(id.trim());
        if (order == null) {
            throw new IllegalArgumentException("Không tìm thấy đơn hàng!");
        }

        HitShop.updateOrderDetails(order);
        orderDAO.updateOrder(id.trim(), order);
        System.out.println("Sửa đơn hàng thành công!");
    }

    @Override
    public void deleteOrder(String id) throws SQLException {
        if (id == null || id.trim().isEmpty()) {
            throw new IllegalArgumentException("Mã đơn hàng không được để trống.");
        }
        orderDAO.deleteOrder(id.trim());
        System.out.println("Xóa đơn hàng thành công!");
    }

    @Override
    public List<Order> getOrders() throws SQLException {
        return orderDAO.findAll();
    }
}