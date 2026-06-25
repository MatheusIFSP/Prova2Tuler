package com.inventory.dao;

import com.inventory.model.Order;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class OrderDAO {

    public void insert(Order o) throws SQLException {
        String sql = "INSERT INTO orders (ORD_NO, PURCH_AMT, ORD_DATE, CUSTOMER_ID, SALESMAN_ID) VALUES (?,?,?,?,?)";
        try (Connection c = ConnectionFactory.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, o.getOrdNo());
            ps.setDouble(2, o.getPurchAmt());
            ps.setDate(3, o.getOrdDate());
            ps.setInt(4, o.getCustomerId());
            ps.setInt(5, o.getSalesmanId());
            ps.executeUpdate();
        }
    }

    public List<Order> listAll() throws SQLException {
        List<Order> list = new ArrayList<>();
        String sql = "SELECT * FROM orders ORDER BY ORD_NO";
        try (Connection c = ConnectionFactory.getConnection();
             PreparedStatement ps = c.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(new Order(
                    rs.getInt("ORD_NO"),
                    rs.getDouble("PURCH_AMT"),
                    rs.getDate("ORD_DATE"),
                    rs.getInt("CUSTOMER_ID"),
                    rs.getInt("SALESMAN_ID")
                ));
            }
        }
        return list;
    }

    public Order findById(int id) throws SQLException {
        String sql = "SELECT * FROM orders WHERE ORD_NO = ?";
        try (Connection c = ConnectionFactory.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Order(
                        rs.getInt("ORD_NO"),
                        rs.getDouble("PURCH_AMT"),
                        rs.getDate("ORD_DATE"),
                        rs.getInt("CUSTOMER_ID"),
                        rs.getInt("SALESMAN_ID")
                    );
                }
            }
        }
        return null;
    }

    public void update(Order o) throws SQLException {
        String sql = "UPDATE orders SET PURCH_AMT=?, ORD_DATE=?, CUSTOMER_ID=?, SALESMAN_ID=? WHERE ORD_NO=?";
        try (Connection c = ConnectionFactory.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setDouble(1, o.getPurchAmt());
            ps.setDate(2, o.getOrdDate());
            ps.setInt(3, o.getCustomerId());
            ps.setInt(4, o.getSalesmanId());
            ps.setInt(5, o.getOrdNo());
            ps.executeUpdate();
        }
    }

    public void delete(int id) throws SQLException {
        String sql = "DELETE FROM orders WHERE ORD_NO=?";
        try (Connection c = ConnectionFactory.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }
}
