<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>User Registration</title>
    <!-- Bootstrap CSS -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
    <!-- Bootstrap Icons -->
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.css">
</head>
<body class="bg-light d-flex justify-content-center align-items-center vh-100">

<div class="card shadow-lg p-4" style="max-width: 500px; width: 100%;">
    <h3 class="text-center mb-4 fw-bold">Register</h3>

    <%
        String error = (String) request.getAttribute("error");
        if (error != null) {
    %>
    <div class="alert alert-danger text-center">
        <%= error %>
    </div>
    <%
        }
    %>

    <form action="register" method="post">
        <div class="mb-3">
            <label for="email" class="form-label fw-semibold">Email</label>
            <input type="email" class="form-control" id="email" name="email" required>
        </div>

        <div class="mb-3">
            <label for="password" class="form-label fw-semibold">Password</label>
            <input type="password" class="form-control" id="password" name="password" required>
        </div>

        <div class="mb-3">
            <label class="form-label fw-semibold">Account Type</label>
            <div class="form-check">
                <input class="form-check-input" type="radio" name="role" id="employer" value="employer" required>
                <label class="form-check-label" for="employer">
                    <i class="bi bi-building"></i> Employer
                </label>
            </div>
            <div class="form-check">
                <input class="form-check-input" type="radio" name="role" id="seeker" value="seeker" required>
                <label class="form-check-label" for="seeker">
                    <i class="bi bi-person-badge"></i> Job Seeker
                </label>
            </div>
        </div>

        <button type="submit" class="btn btn-success w-100">
            <i class="bi bi-person-plus-fill"></i> Register
        </button>
    </form>

    <div class="text-center mt-3">
        <a href="login.jsp" class="text-decoration-none">
            <i class="bi bi-box-arrow-in-right"></i> Already have an account? Login
        </a>
    </div>
</div>

<!-- Bootstrap Bundle with Popper -->
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>

</body>
</html>
