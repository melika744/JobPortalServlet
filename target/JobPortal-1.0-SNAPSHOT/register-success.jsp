<%@ include file="auth_check.jsp" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Registration Successful</title>
    <!-- Bootstrap CSS -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
    <!-- Bootstrap Icons -->
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.css">
</head>
<body class="bg-light d-flex justify-content-center align-items-center vh-100">

<div class="card shadow-lg p-4 text-center" style="max-width: 400px; width: 100%;">
    <h3 class="fw-bold text-success mb-3">
        <i class="bi bi-check-circle-fill"></i> Registration Successful!
    </h3>
    <p class="mb-4">Your account has been created successfully.</p>
    <a href="login.jsp" class="btn btn-primary w-100">
        <i class="bi bi-box-arrow-in-right"></i> Go to Login
    </a>
</div>

<!-- Bootstrap Bundle with Popper -->
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>

</body>
</html>


