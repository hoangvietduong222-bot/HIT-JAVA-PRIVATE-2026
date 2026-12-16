package controller;

import dto.CustomerDTO;
import dto.OrderDTO;
import dto.ProductDTO;
import model.Order;
import service.OrderService;
import service.impl.OrderServiceImpl;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

public class OrderController {
    private final OrderService orderService = new OrderServiceImpl();

    public String addOrder(OrderDTO orderDTO) {
        try {
            orderService.addOrder(orderDTO);
            return "Thêm đơn hàng thành công!";
        } catch (IllegalArgumentException e) {
            return e.getMessage();
        } catch (SQLException e) {
            return "Lỗi cơ sở dữ liệu: " + e.getMessage();
        }
    }

    public String getOrderList() {
        try {
            List<Order> orders = orderService.getOrders();
            if (orders.isEmpty()) {
                return "Danh sách đơn hàng trống!";
            }
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < orders.size(); i++) {
                if (i > 0) {
                    sb.append(System.lineSeparator());
                }
                sb.append(orders.get(i));
            }
            return sb.toString();
        } catch (SQLException e) {
            return "Lỗi cơ sở dữ liệu: " + e.getMessage();
        }
    }

    public String updateOrderId(String id, String newId) {
        try {
            orderService.updateOrderId(id, newId);
            return "Sửa đơn hàng thành công!";
        } catch (IllegalArgumentException e) {
            return e.getMessage();
        } catch (SQLException e) {
            return "Lỗi cơ sở dữ liệu: " + e.getMessage();
        }
    }

    public String updateOrderCustomer(String id, CustomerDTO customerDTO) {
        try {
            orderService.updateOrderCustomer(id, customerDTO);
            return "Sửa đơn hàng thành công!";
        } catch (IllegalArgumentException e) {
            return e.getMessage();
        } catch (SQLException e) {
            return "Lỗi cơ sở dữ liệu: " + e.getMessage();
        }
    }

    public String updateOrderProduct(String id, ProductDTO productDTO) {
        try {
            orderService.updateOrderProduct(id, productDTO);
            return "Sửa đơn hàng thành công!";
        } catch (IllegalArgumentException e) {
            return e.getMessage();
        } catch (SQLException e) {
            return "Lỗi cơ sở dữ liệu: " + e.getMessage();
        }
    }

    public String updateOrderQuantity(String id, int quantity) {
        try {
            orderService.updateOrderQuantity(id, quantity);
            return "Sửa đơn hàng thành công!";
        } catch (IllegalArgumentException e) {
            return e.getMessage();
        } catch (SQLException e) {
            return "Lỗi cơ sở dữ liệu: " + e.getMessage();
        }
    }

    public String deleteOrder(String id) {
        try {
            orderService.deleteOrder(id);
            return "Xóa đơn hàng thành công!";
        } catch (IllegalArgumentException e) {
            return e.getMessage();
        } catch (SQLException e) {
            return "Lỗi cơ sở dữ liệu: " + e.getMessage();
        }
    }

    public String saveOrders() {
        try {
            orderService.saveOrdersToFile();
            return "Lưu danh sách đơn hàng thành công.";
        } catch (SQLException e) {
            return "Lỗi cơ sở dữ liệu: " + e.getMessage();
        } catch (IOException e) {
            return "Không thể ghi file.";
        }
    }

    public String readOrders() {
        try {
            List<String> lines = orderService.readOrdersFromFile();
            if (lines.isEmpty()) {
                return "File không có đơn hàng nào.";
            }
            return String.join(System.lineSeparator(), lines);
        } catch (FileNotFoundException e) {
            return "Không tìm thấy file orders.txt.";
        } catch (IOException e) {
            return "Không thể đọc file.";
        }
    }
}
