package dao;

import model.Customer;

import java.sql.SQLException;

public interface CustomerDAO {
    void addCustomer(Customer customer) throws SQLException;
    Customer findById(String id) throws SQLException;
}
