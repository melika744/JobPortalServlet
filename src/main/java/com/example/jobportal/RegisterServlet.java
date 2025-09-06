package com.example.jobportal;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.security.MessageDigest;
import java.sql.ResultSet;
import java.util.UUID;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import org.mindrot.jbcrypt.BCrypt;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String email = request.getParameter("email");
        String password = request.getParameter("password");
        String role = request.getParameter("role");
        String hashedPassword = BCrypt.hashpw(password, BCrypt.gensalt());
        boolean isEmployer = "employer".equals(role);
        boolean isSeeker = "seeker".equals(role);
        String token = UUID.randomUUID().toString();
        try (Connection conn = DBUtil.getConnection()) {
            String checkSql = "SELECT id FROM custom_user WHERE email=?";
            PreparedStatement checkStmt = conn.prepareStatement(checkSql);
            checkStmt.setString(1, email);
            ResultSet rs = checkStmt.executeQuery();

            if (rs.next()) {
                request.setAttribute("error", "Email is already registered.");
                request.getRequestDispatcher("register.jsp").forward(request, response);
                return;
            }
            String sql = "INSERT INTO custom_user (email, password, is_employer, is_seeker, is_active, is_staff, verification_token) VALUES (?, ?, ?, ?, ?, ?, ?)";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, email);
            stmt.setString(2, hashedPassword);
            stmt.setBoolean(3, isEmployer);
            stmt.setBoolean(4, isSeeker);
            stmt.setBoolean(5, false);
            stmt.setBoolean(6, false);
            stmt.setString(7, token);
            stmt.executeUpdate();
            String verificationLink = "http://localhost:8080/JobPortal_war_exploded/verify-email?token=" + token;
            String subject = "Verify Your Email";
            String body = "Hello,\n\nClick this link to verify your email:\n" + verificationLink;
            EmailUtil.sendEmail(email, subject, body);
        } catch (Exception e) {
            e.printStackTrace();
        }

        request.getRequestDispatcher("verify-notice.jsp").forward(request, response);

    }
}
