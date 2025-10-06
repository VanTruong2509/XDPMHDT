package org.example.controller;

import org.example.model.User;
import org.example.utils.LoggerUtil;
import org.example.utils.DatabaseUtil;

import java.sql.*;

public class AuthController {

    public User login(String username, String password) {
        try (Connection conn = DatabaseUtil.getConnection()) {
            String sql = "SELECT * FROM users WHERE username = ? AND password = ?";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, username);
            stmt.setString(2, password);

            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                User user = new User(username, rs.getString("role"));
                LoggerUtil.log("Người dùng đăng nhập: " + username);
                return user;
            } else {
                System.out.println("Sai tên đăng nhập hoặc mật khẩu!");
                LoggerUtil.log("Đăng nhập thất bại: " + username);
                return null;
            }
        } catch (SQLException e) {
            System.err.println("Lỗi đăng nhập: " + e.getMessage());
            return null;
        }
    }

    public void logout(User user) {
        if (user != null) {
            LoggerUtil.log("Người dùng đăng xuất: " + user.getName());
            System.out.println("Đã đăng xuất thành công!");
        }
    }
}
