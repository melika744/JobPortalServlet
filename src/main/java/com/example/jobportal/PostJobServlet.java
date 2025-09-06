package com.example.jobportal;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;

@WebServlet("/post-job")
public class PostJobServlet extends HttpServlet {
    protected void doPost(HttpServletRequest req, HttpServletResponse res) throws IOException {
        HttpSession session = req.getSession(false);
        if (session == null || ((HttpSession) session).getAttribute("userId") == null || !(Boolean) session.getAttribute("isEmployer")) {
            res.sendRedirect("login.jsp");
            return;
        }

        int employerId = (int) session.getAttribute("userId");
        String title = req.getParameter("title");
        String description = req.getParameter("description");
        String location = req.getParameter("location");
        double salary = Double.parseDouble(req.getParameter("salary"));

        try (Connection conn = DBUtil.getConnection()) {
            String sql = "INSERT INTO job (employer_id, title, description, location, salary) VALUES (?, ?, ?, ?, ?)";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1, employerId);
            stmt.setString(2, title);
            stmt.setString(3, description);
            stmt.setString(4, location);
            stmt.setDouble(5, salary);
            stmt.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }

        res.sendRedirect("dashboard");
    }
}

