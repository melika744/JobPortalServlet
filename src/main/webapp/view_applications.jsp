<%@ page import="java.util.*" %>
<%@ page session="true" %>
<%@ include file="auth_check.jsp" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Applicants for Your Jobs</title>
    <!-- Bootstrap CSS -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
    <!-- Bootstrap Icons -->
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.css">
</head>
<body class="bg-light">

<div class="container mt-5">
    <h2 class="fw-bold text-center mb-4">Applicants for Your Jobs</h2>

    <%
        List<Map<String, Object>> apps = (List<Map<String, Object>>) request.getAttribute("applications");
        if (apps != null && !apps.isEmpty()) {
    %>

    <div class="card shadow-sm">
        <div class="card-body">
            <div class="table-responsive">
                <table class="table table-hover align-middle">
                    <thead class="table-primary">
                    <tr>
                        <th scope="col">Job Title</th>
                        <th scope="col">Seeker Email</th>
                        <th scope="col">Resume</th>
                        <th scope="col">Applied At</th>
                    </tr>
                    </thead>
                    <tbody>
                    <% for (Map<String, Object> app : apps) { %>
                    <tr>
                        <td class="fw-semibold"><%= app.get("job_title") %></td>
                        <td><i class="bi bi-envelope-fill text-secondary"></i> <%= app.get("seeker_email") %></td>
                        <td>
                            <a href="<%= app.get("resume") %>" target="_blank" class="btn btn-sm btn-outline-primary">
                                <i class="bi bi-file-earmark-text"></i> View Resume
                            </a>
                        </td>
                        <td><span class="text-muted"><i class="bi bi-calendar-event"></i> <%= app.get("applied_at") %></span></td>
                    </tr>
                    <% } %>
                    </tbody>
                </table>
            </div>
        </div>
    </div>

    <% } else { %>
    <div class="alert alert-info text-center shadow-sm">
        <i class="bi bi-info-circle"></i> No applications yet.
    </div>
    <% } %>
</div>

<!-- Bootstrap Bundle with Popper -->
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>

</body>
</html>
