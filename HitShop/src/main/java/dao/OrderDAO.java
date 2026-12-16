package dao;

import model.Order;

import java.sql.SQLException;
import java.util.List;

public interface OrderDAO {
    void addOrder(Order order) throws SQLException;
    Order findById(String id) throws SQLException;
    List<Order> findAll() throws SQLException;
    boolean updateOrder(String oldId, Order order) throws SQLException;
    boolean deleteOrder(String id) throws SQLException;
}
