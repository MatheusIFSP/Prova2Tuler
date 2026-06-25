package com.inventory.dao;

import com.inventory.model.Salesman;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class SalesmanDAO {

    public void insert(Salesman s) throws SQLException {
        String sql = "INSERT INTO salesman (SALESMAN_ID, NAME, CITY, COMMISSION) VALUES (?,?,?,?)";
        try (Connection c = ConnectionFactory.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, s.getSalesmanId());
            ps.setString(2, s.getName());
            ps.setString(3, s.getCity());
            ps.setDouble(4, s.getCommission());
            ps.executeUpdate();
        }
    }

    public List<Salesman> listAll() throws SQLException {
        List<Salesman> list = new ArrayList<>();
        String sql = "SELECT * FROM salesman ORDER BY SALESMAN_ID";
        try (Connection c = ConnectionFactory.getConnection();
             PreparedStatement ps = c.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Salesman s = new Salesman();
                s.setSalesmanId(rs.getInt("SALESMAN_ID"));
                s.setName(rs.getString("NAME"));
                s.setCity(rs.getString("CITY"));
                s.setCommission(rs.getDouble("COMMISSION"));
                list.add(s);
            }
        }
        return list;
    }

    public Salesman findById(int id) throws SQLException {
        String sql = "SELECT * FROM salesman WHERE SALESMAN_ID = ?";
        try (Connection c = ConnectionFactory.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Salesman(
                        rs.getInt("SALESMAN_ID"),
                        rs.getString("NAME"),
                        rs.getString("CITY"),
                        rs.getDouble("COMMISSION")
                    );
                }
            }
        }
        return null;
    }

    public void update(Salesman s) throws SQLException {
        String sql = "UPDATE salesman SET NAME=?, CITY=?, COMMISSION=? WHERE SALESMAN_ID=?";
        try (Connection c = ConnectionFactory.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, s.getName());
            ps.setString(2, s.getCity());
            ps.setDouble(3, s.getCommission());
            ps.setInt(4, s.getSalesmanId());
            ps.executeUpdate();
        }
    }

    public void delete(int id) throws SQLException {
        String sql = "DELETE FROM salesman WHERE SALESMAN_ID=?";
        try (Connection c = ConnectionFactory.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }
}
