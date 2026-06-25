package com.inventory.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConnectionFactory {

    public static Connection getConnection() throws SQLException {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            throw new SQLException(e);
        }
        
        String url = "jdbc:mysql://localhost:3306/sistema_inventario";
        String user = "root";
        String password = "";
        
        return DriverManager.getConnection(url, user, password);
    }
}