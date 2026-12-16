package dao;

import model.Order;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

public class OrderFileStore {
    private final String filePath;

    public OrderFileStore(String filePath) {
        this.filePath = filePath;
    }

    // Ghi danh sách đơn hàng hiện tại ra file theo định dạng: orderId|customerId|productId|quantity
    public void writeOrders(List<Order> orders) throws IOException {
        try (BufferedWriter writer = new BufferedWriter(
                new OutputStreamWriter(new FileOutputStream(filePath), StandardCharsets.UTF_8))) {
            for (Order order : orders) {
                String line = order.getId() + "|"
                        + order.getCustomer().getId() + "|"
                        + order.getProduct().getId() + "|"
                        + order.getQuantity();
                writer.write(line);
                writer.newLine();
            }
        }
    }
    // Đọc danh sách các dòng đơn hàng từ file
    public List<String> readOrders() throws IOException {
        List<String> lines = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(
                new InputStreamReader(new FileInputStream(filePath), StandardCharsets.UTF_8))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (!line.trim().isEmpty()) {
                    lines.add(line);
                }
            }
        }
        return lines;
    }
}