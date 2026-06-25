package com.inventory.dao;

import com.inventory.model.Customer;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CustomerDAO {

    public void insert(Customer cu) throws SQLException {
        String sql = "INSERT INTO customer (CUSTOMER_ID, CUST_NAME, CITY, GRADE, SALESMAN_ID) VALUES (?,?,?,?,?)";
        try (Connection c = ConnectionFactory.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, cu.getCustomerId());
            ps.setString(2, cu.getCustName());
            ps.setString(3, cu.getCity());
            ps.setInt(4, cu.getGrade());
            ps.setInt(5, cu.getSalesmanId());
            ps.executeUpdate();
        }
    }

    public List<Customer> listAll() throws SQLException {
        List<Customer> list = new ArrayList<>();
        String sql = "SELECT * FROM customer ORDER BY CUSTOMER_ID";
        try (Connection c = ConnectionFactory.getConnection();
             PreparedStatement ps = c.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(new Customer(
                    rs.getInt("CUSTOMER_ID"),
                    rs.getString("CUST_NAME"),
                    rs.getString("CITY"),
                    rs.getInt("GRADE"),
                    rs.getInt("SALESMAN_ID")
                ));
            }
        }
        return list;
    }

    public Customer findById(int id) throws SQLException {
        String sql = "SELECT * FROM customer WHERE CUSTOMER_ID = ?";
        try (Connection c = ConnectionFactory.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Customer(
                        rs.getInt("CUSTOMER_ID"),
                        rs.getString("CUST_NAME"),
                        rs.getString("CITY"),
                        rs.getInt("GRADE"),
                        rs.getInt("SALESMAN_ID")
                    );
                }
            }
        }
        return null;
    }

    public void update(Customer cu) throws SQLException {
        String sql = "UPDATE customer SET CUST_NAME=?, CITY=?, GRADE=?, SALESMAN_ID=? WHERE CUSTOMER_ID=?";
        try (Connection c = ConnectionFactory.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, cu.getCustName());
            ps.setString(2, cu.getCity());
            ps.setInt(3, cu.getGrade());
            ps.setInt(4, cu.getSalesmanId());
            ps.setInt(5, cu.getCustomerId());
            ps.executeUpdate();
        }
    }

    public void delete(int id) throws SQLException {
        String sql = "DELETE FROM customer WHERE CUSTOMER_ID=?";
        try (Connection c = ConnectionFactory.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }
}
