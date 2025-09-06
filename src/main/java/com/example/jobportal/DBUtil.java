package com.example.jobportal;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
public class DBUtil {
    private static final String DB_URL = "jdbc:postgresql://localhost:5432/Jokar";
    private static final String DB_USER = "postgres";
    private static final String DB_PASSWORD = "farzad2010";

    static {
        try {
            Class.forName("org.postgresql.Driver"); // Load the driver
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }
    }

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
    }
}

