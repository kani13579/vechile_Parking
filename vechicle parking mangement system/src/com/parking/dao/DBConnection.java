package com.parking.dao;

import java.sql.*;

public class DBConnection {
    public static Connection getConnection() {
        try {
            return DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/parking_db",
                "root",
                "Kani@123"
            );
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}