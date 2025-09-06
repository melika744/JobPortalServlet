<%@ page import="java.sql.*" %>
<%@ page import="com.example.jobportal.DBUtil" %>
<%@ page session="true" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Apply to Job</title>
    <!-- Bootstrap CSS -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
    <!-- Bootstrap Icons -->
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.css">
</head>
<body class="bg-light d-flex justify-content-center align-items-center py-5">

<%
    HttpSession session1 = request.getSession(false);
    if (session1 == null || session1.getAttribute("userId") == null || !(Boolean.TRUE.equals(session1.getAttribute("isSeeker")))) {
        response.sendRedirect("login.jsp");
        return;
    }

    String jobIdParam = request.getParameter("jobId");
    int jobId = 0;
    boolean jobValid = false;
    String title = "", description = "", location = "";
    double salary = 0.0;

    if (jobIdParam != null) {
        try {
            jobId = Integer.parseInt(jobIdParam);

            Connection conn = DBUtil.getConnection();
            PreparedStatement stmt = conn.prepareStatement("SELECT * FROM job WHERE id = ?");
            stmt.setInt(1, jobId);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                jobValid = true;
                title = rs.getString("title");
                description = rs.getString("description");
                location = rs.getString("location");
                salary = rs.getDouble("salary");
            }

            rs.close();
            stmt.close();
            conn.close();
        } catch (Exception e) {
            jobValid = false;
        }
    }
%>

<div class="container">
    <% if (!jobValid) { %>
    <div class="alert alert-danger text-center shadow-sm">
        <i class="bi bi-exclamation-triangle-fill"></i> Job not found or invalid job ID.
    </div>
    <% } else { %>
    <div class="card shadow-lg p-4 mx-auto" style="max-width: 600px;">
        <h3 class="fw-bold mb-3"><i class="bi bi-briefcase-fill"></i> Apply to: <%= title %></h3>
        <p><strong>Description:</strong> <%= description %></p>
        <p><strong>Location:</strong> <%= location %></p>
        <p><strong>Salary:</strong> $<%= salary %></p>

        <% if (request.getAttribute("error") != null) { %>
        <div class="alert alert-danger">
            <%= request.getAttribute("error") %>
        </div>
        <% } %>

        <form action="apply-job?jobId=<%=jobId %>" method="post" enctype="multipart/form-data">
            <div class="mb-3">
                <label for="resume" class="form-label fw-semibold">Upload Resume</label>
                <input type="file" class="form-control" name="resume" id="resume" required>
            </div>

            <button type="submit" class="btn btn-primary w-100">
                <i class="bi bi-file-earmark-arrow-up"></i> Submit Application
            </button>
        </form>
    </div>
    <% } %>
</div>

<!-- Bootstrap Bundle with Popper -->
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>

</body>
</html>
