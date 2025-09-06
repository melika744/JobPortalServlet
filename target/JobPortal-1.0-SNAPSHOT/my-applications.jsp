<%@ page import="java.util.*" %>
<%@ include file="navbar.jsp" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>My Applications</title>
    <!-- Bootstrap CSS -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="bg-light">

<div class="container mt-5">
    <h2 class="fw-bold text-center mb-4">My Applications</h2>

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
                        <th scope="col">Location</th>
                        <th scope="col">Description</th>
                        <th scope="col">Resume</th>
                        <th scope="col">Applied At</th>
                    </tr>
                    </thead>
                    <tbody>
                    <% for (Map<String, Object> app : apps) { %>
                    <tr>
                        <td class="fw-semibold"><%= app.get("title") %></td>
                        <td><i class="bi bi-geo-alt-fill text-danger"></i> <%= app.get("location") %></td>
                        <td><%= app.get("description") %></td>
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
        <i class="bi bi-info-circle"></i> You have not applied to any jobs yet.
    </div>
    <% } %>
</div>

<!-- Bootstrap Bundle with Popper -->
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
<!-- Bootstrap Icons -->
<link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.css">

</body>
</html>
