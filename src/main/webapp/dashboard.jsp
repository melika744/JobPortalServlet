<%@ page session="true" %>
<%@ page import="java.util.*, java.math.*" %>
<%@ include file="auth_check.jsp" %>
<%@ include file="navbar.jsp" %>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Dashboard</title>
    <!-- Bootstrap CSS -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="bg-light">

<div class="container mt-5">
    <div class="text-center mb-4">
        <h2 class="fw-bold">Welcome to your Dashboard</h2>
    </div>

    <%
        isEmployer = (Boolean) session.getAttribute("isEmployer");
        List<Map<String, Object>> jobs = (List<Map<String, Object>>) request.getAttribute("jobs");

        if (isEmployer != null && isEmployer) {
    %>

    <div class="card shadow-sm mb-4">
        <div class="card-header bg-primary text-white">
            <h3 class="mb-0">Your Posted Jobs</h3>
        </div>
        <div class="card-body">
            <%
                if (jobs != null && !jobs.isEmpty()) {
            %>
            <div class="list-group">
                <% for (Map<String, Object> job : jobs) { %>
                <div class="list-group-item list-group-item-action mb-2 rounded shadow-sm">
                    <h5 class="fw-bold text-dark"><%= job.get("title") %></h5>
                    <p class="mb-1"><i class="bi bi-geo-alt-fill text-danger"></i> Location: <%= job.get("location") %></p>
                    <p class="mb-1"><i class="bi bi-cash-coin text-success"></i> Salary: <%= job.get("salary") %></p>
                    <small class="text-muted"><i class="bi bi-calendar-event"></i> Posted: <%= job.get("posted_at") %></small>
                </div>
                <% } %>
            </div>
            <%
            } else {
            %>
            <p class="text-muted">You haven't posted any jobs yet.</p>
            <%
                }
            %>
        </div>
    </div>

    <%
    } else {
    %>
    <div class="alert alert-info shadow-sm">
        <i class="bi bi-person-badge"></i> You are logged in as a job seeker.
    </div>
    <%
        }
    %>
</div>

<!-- Bootstrap Bundle with Popper -->
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
<!-- Bootstrap Icons -->
<link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.css">

</body>
</html>
