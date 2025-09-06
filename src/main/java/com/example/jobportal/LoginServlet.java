package com.example.jobportal;

import org.mindrot.jbcrypt.BCrypt;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {
    protected void doPost(HttpServletRequest req, HttpServletResponse res) throws IOException, ServletException {
        String email = req.getParameter("email");
        String password = req.getParameter("password");

        try (Connection conn = DBUtil.getConnection()) {
            String sql = "SELECT id, password, is_employer, is_seeker,is_active FROM custom_user WHERE email=?";

            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, email);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                if (!rs.getBoolean("is_active")) {
                    req.setAttribute("error", "Please verify your email before logging in.");
                    req.getRequestDispatcher("login.jsp").forward(req, res);
                    return;
                }
                String storedHash = rs.getString("password");
                if (BCrypt.checkpw(password, storedHash)) {
                    HttpSession session = req.getSession();
                    session.setAttribute("userId", rs.getInt("id"));
                    session.setAttribute("isEmployer", rs.getBoolean("is_employer"));
                    session.setAttribute("isSeeker", rs.getBoolean("is_seeker"));
                    res.sendRedirect("dashboard");
                } else {
                    req.setAttribute("error", "Invalid email or password.");
                    req.getRequestDispatcher("login.jsp").forward(req, res);
                }
            } else {
                req.setAttribute("error", "Invalid email or password.");
                req.getRequestDispatcher("login.jsp").forward(req, res);
            }
        } catch (Exception e) {
            e.printStackTrace();
            req.setAttribute("error", "Internal error occurred.");
            req.getRequestDispatcher("login.jsp").forward(req, res);
        }
    }
}


