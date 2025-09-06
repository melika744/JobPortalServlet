package com.example.jobportal;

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
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@WebServlet("/dashboard")
public class DashboardServlet extends HttpServlet {
    protected void doGet(HttpServletRequest req, HttpServletResponse res) throws IOException, ServletException, IOException {
        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("userId") == null) {
            res.sendRedirect("login.jsp");
            return;
        }

        int userId = (Integer) session.getAttribute("userId");
        boolean isEmployer = (Boolean) session.getAttribute("isEmployer");

        if (isEmployer) {
            try (Connection conn = DBUtil.getConnection()) {
                String sql = "SELECT id, title, location, salary, posted_at FROM job WHERE employer_id = ?";
                PreparedStatement stmt = conn.prepareStatement(sql);
                stmt.setInt(1, userId);
                ResultSet rs = stmt.executeQuery();

                List<Map<String, Object>> jobs = new ArrayList<>();
                while (rs.next()) {
                    Map<String, Object> job = new HashMap<>();
                    job.put("id", rs.getInt("id"));
                    job.put("title", rs.getString("title"));
                    job.put("location", rs.getString("location"));
                    job.put("salary", rs.getBigDecimal("salary"));
                    job.put("posted_at", rs.getTimestamp("posted_at"));
                    jobs.add(job);
                }

                req.setAttribute("jobs", jobs);
                req.getRequestDispatcher("dashboard.jsp").forward(req, res);
            } catch (Exception e) {
                e.printStackTrace();
                res.sendError(500, "Error loading dashboard.");
            }
        } else {
            req.getRequestDispatcher("dashboard.jsp").forward(req, res);
        }
    }
}

