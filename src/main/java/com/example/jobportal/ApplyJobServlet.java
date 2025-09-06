package com.example.jobportal;

import javax.servlet.*;
import javax.servlet.annotation.MultipartConfig;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.*;
import java.sql.*;
import java.nio.file.*;

@WebServlet("/apply-job")
@MultipartConfig
public class ApplyJobServlet extends HttpServlet {
    protected void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("userId") == null || !(Boolean.TRUE.equals(session.getAttribute("isSeeker")))) {
            res.sendRedirect("login.jsp");
            return;
        }

        int seekerId = (int) session.getAttribute("userId");
        int jobId = Integer.parseInt(req.getParameter("jobId"));
        Part filePart = req.getPart("resume");

        try (Connection conn = DBUtil.getConnection()) {
            PreparedStatement checkStmt = conn.prepareStatement(
                    "SELECT COUNT(*) FROM application WHERE job_id = ? AND seeker_id = ?"
            );
            checkStmt.setInt(1, jobId);
            checkStmt.setInt(2, seekerId);
            ResultSet checkRs = checkStmt.executeQuery();
            checkRs.next();
            if (checkRs.getInt(1) > 0) {
                req.setAttribute("error", "You have already applied for this job.");
                req.getRequestDispatcher("upload-resume.jsp?jobId=" + jobId).forward(req, res);
                return;
            }

            String fileName = Paths.get(filePart.getSubmittedFileName()).getFileName().toString();
            String uploadPath = getServletContext().getRealPath("") + File.separator + "resumes";
            File uploadDir = new File(uploadPath);
            if (!uploadDir.exists()) uploadDir.mkdir();

            String filePath = uploadPath + File.separator + fileName;
            filePart.write(filePath);

            PreparedStatement stmt = conn.prepareStatement(
                    "INSERT INTO application (job_id, seeker_id, resume_path, applied_at) VALUES (?, ?, ?, NOW())"
            );
            stmt.setInt(1, jobId);
            stmt.setInt(2, seekerId);
            stmt.setString(3, "resumes/" + fileName);
            stmt.executeUpdate();

            res.sendRedirect("my-applications");
        } catch (Exception e) {
            e.printStackTrace();
            res.sendError(500, "Application failed.");
        }
    }
}
