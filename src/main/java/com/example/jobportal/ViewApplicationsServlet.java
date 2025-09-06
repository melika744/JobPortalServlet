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

@WebServlet("/view-applications")
public class ViewApplicationsServlet extends HttpServlet {
    protected void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        HttpSession session = req.getSession(false);
        if (session == null || ((HttpSession) session).getAttribute("userId") == null || !(Boolean) session.getAttribute("isEmployer")) {
            res.sendRedirect("login.jsp");
            return;
        }

        int employerId = (Integer) session.getAttribute("userId");

        try (Connection conn = DBUtil.getConnection()) {
            String sql = """
                SELECT a.id, a.resume_path, a.applied_at,
                       cu.email AS seeker_email,
                       j.title AS job_title
                FROM application a
                JOIN job j ON a.job_id = j.id
                JOIN custom_user cu ON a.seeker_id = cu.id
                WHERE j.employer_id = ?
                ORDER BY a.applied_at DESC
            """;

            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1, employerId);
            ResultSet rs = stmt.executeQuery();

            List<Map<String, Object>> applications = new ArrayList<>();
            while (rs.next()) {
                Map<String, Object> app = new HashMap<>();
                app.put("resume", rs.getString("resume_path"));
                app.put("applied_at", rs.getTimestamp("applied_at"));
                app.put("seeker_email", rs.getString("seeker_email"));
                app.put("job_title", rs.getString("job_title"));
                applications.add(app);
            }

            req.setAttribute("applications", applications);
            req.getRequestDispatcher("view_applications.jsp").forward(req, res);
        } catch (Exception e) {
            e.printStackTrace();
            res.sendError(500, "Failed to load applications.");
        }
    }
}

