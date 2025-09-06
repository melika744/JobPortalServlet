<%@ page import="java.sql.*" %>
<%@ page import="com.example.jobportal.DBUtil" %>
<%@ page session="true" %>
<%@ include file="navbar.jsp" %>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Available Jobs</title>
    <!-- Bootstrap CSS -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="bg-light">

<div class="container mt-5">
    <h2 class="fw-bold mb-4 text-center">Available Jobs</h2>

    <div class="row">
        <%
            isSeeker = (Boolean) session.getAttribute("isSeeker");
            isEmployer = (Boolean) session.getAttribute("isEmployer");

            Connection conn = DBUtil.getConnection();
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM job");

            while (rs.next()) {
        %>
        <div class="col-md-6 col-lg-4 mb-4">
            <div class="card shadow-sm h-100">
                <div class="card-body d-flex flex-column">
                    <h5 class="card-title fw-bold"><%= rs.getString("title") %></h5>
                    <p class="card-text"><%= rs.getString("description") %></p>
                    <p class="mb-1"><i class="bi bi-geo-alt-fill text-danger"></i> <%= rs.getString("location") %></p>
                    <p class="mb-3"><i class="bi bi-cash-coin text-success"></i> $<%= rs.getDouble("salary") %></p>

                    <% if (isSeeker != null && isSeeker) { %>
                    <form action="upload-resume.jsp" method="get" class="mt-auto">
                        <input type="hidden" name="jobId" value="<%= rs.getInt("id") %>">
                        <button type="submit" class="btn btn-primary w-100">
                            <i class="bi bi-file-earmark-arrow-up"></i> Apply
                        </button>
                    </form>
                    <% } %>
                </div>
            </div>
        </div>
        <% }
            rs.close();
            conn.close();
        %>
    </div>
</div>

<!-- Bootstrap Bundle with Popper -->
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
<!-- Bootstrap Icons -->
<link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.css">

</body>
</html>
