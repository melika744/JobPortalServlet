package com.example.jobportal;

import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.sql.*;
import java.util.*;

@WebServlet("/my-applications")
public class MyApplicationsServlet extends HttpServlet {
    protected void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("userId") == null || !(Boolean.TRUE.equals(session.getAttribute("isSeeker")))) {
            res.sendRedirect("login.jsp");
            return;
        }

        int seekerId = (Integer) session.getAttribute("userId");

        try (Connection conn = DBUtil.getConnection()) {
            String sql = """
                SELECT a.applied_at, a.resume_path,
                       j.title, j.location, j.description
                FROM application a
                JOIN job j ON a.job_id = j.id
                WHERE a.seeker_id = ?
                ORDER BY a.applied_at DESC
            """;

            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1, seekerId);
            ResultSet rs = stmt.executeQuery();

            List<Map<String, Object>> apps = new ArrayList<>();
            while (rs.next()) {
                Map<String, Object> app = new HashMap<>();
                app.put("title", rs.getString("title"));
                app.put("location", rs.getString("location"));
                app.put("description", rs.getString("description"));
                app.put("resume", rs.getString("resume_path"));
                app.put("applied_at", rs.getTimestamp("applied_at"));
                apps.add(app);
            }

            req.setAttribute("applications", apps);
            req.getRequestDispatcher("my-applications.jsp").forward(req, res);
        } catch (Exception e) {
            e.printStackTrace();
            res.sendError(500, "Unable to load applications.");
        }
    }
}

