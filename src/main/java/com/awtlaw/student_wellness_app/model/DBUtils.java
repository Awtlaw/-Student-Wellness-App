package com.awtlaw.student_wellness_app.model;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
public class DBUtils {
    // 🔧 CHANGE THESE to match your MySQL setup
    private static final String URL =
            "jdbc:mysql://localhost:3306/student_wellness_app";

    private static final String USER = "root";
    private static final String PASSWORD = "badbad";

    private static Connection connection;

    public static Connection getConnection() {

        try {
          //  Class.forName("com.mysql.cj.jdbc.Driver");
            if (connection == null || connection.isClosed()) {
                connection = DriverManager.getConnection(URL, USER, PASSWORD);
                System.out.println("✅ Database connected successfully!");
            }

            return connection;

        } catch (SQLException e) {
            System.out.println("❌ Database connection failed!");
            e.printStackTrace();

            throw new RuntimeException("Database connection failed");
        }
    }
}
