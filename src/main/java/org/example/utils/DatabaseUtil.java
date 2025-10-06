package org.example.utils;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseUtil {
    private static final String DB_URL = "jdbc:sqlite:drug_prevention.db";

    static {
        try {
            Connection conn = getConnection();
            conn.createStatement().execute("""
                CREATE TABLE IF NOT EXISTS users (
                    id INTEGER PRIMARY KEY AUTOINCREMENT,
                    username TEXT UNIQUE,
                    password TEXT,
                    role TEXT
                );
            """);
            conn.createStatement().execute("""
                INSERT OR IGNORE INTO users (username, password, role) VALUES
                ('admin', '123', 'admin'),
                ('teacher', '123', 'teacher'),
                ('student', '123', 'student');
            """);
            conn.close();
        } catch (SQLException e) {
            System.err.println("Không thể khởi tạo database: " + e.getMessage());
        }
    }

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(DB_URL);
    }
}
