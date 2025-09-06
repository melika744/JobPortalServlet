package com.example.jobportal;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

@WebServlet("/verify-email")
public class VerifyEmailServlet extends HttpServlet {
    protected void doGet(HttpServletRequest req, HttpServletResponse res) throws IOException, ServletException {
        String token = req.getParameter("token");
        if (token == null || token.isEmpty()) {
            res.sendRedirect("register.jsp?error=Invalid verification link.");
            return;
        }

        try (Connection conn = DBUtil.getConnection()) {
            PreparedStatement stmt = conn.prepareStatement("SELECT id FROM custom_user WHERE verification_token = ?");
            stmt.setString(1, token);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                int userId = rs.getInt("id");
                PreparedStatement update = conn.prepareStatement("UPDATE custom_user SET is_active = true, verification_token = NULL WHERE id = ?");
                update.setInt(1, userId);
                update.executeUpdate();
                res.sendRedirect("login.jsp?message=Email verified! Please log in.");
            } else {
                res.sendRedirect("register.jsp?error=Invalid or expired token.");
            }
        } catch (Exception e) {
            e.printStackTrace();
            res.sendError(500, "Verification failed.");
        }
    }
}
