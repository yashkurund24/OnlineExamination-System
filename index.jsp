<%@page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Online Examination System</title>

    <meta name="viewport" content="width=device-width, initial-scale=1">

    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css"
          rel="stylesheet">
</head>

<body class="bg-light">

    <!-- Navigation Bar -->
    <nav class="navbar navbar-dark bg-dark">
        <div class="container">
            <a class="navbar-brand fw-bold" href="index.jsp">
                Online Examination System
            </a>
        </div>
    </nav>

    <!-- Main Section -->
    <div class="container text-center mt-5">

        <h1 class="fw-bold">Welcome to Online Examination System</h1>

        <p class="text-secondary mt-3">
            Conduct and attend examinations online with ease.
        </p>

        <div class="row justify-content-center mt-5">

            <!-- Admin Login -->
            <div class="col-md-4 mb-3">
                <div class="card shadow p-4">
                    <h4>Admin</h4>
                    <p>Create exams and add MCQ questions.</p>

                    <a href="admin-login.jsp"
                       class="btn btn-primary">
                        Admin Login
                    </a>
                </div>
            </div>

            <!-- Student Login -->
            <div class="col-md-4 mb-3">
                <div class="card shadow p-4">
                    <h4>Student</h4>
                    <p>Login to attend available examinations.</p>

                    <a href="student-login.jsp"
                       class="btn btn-success">
                        Student Login
                    </a>
                </div>
            </div>

            <!-- Student Registration -->
            <div class="col-md-4 mb-3">
                <div class="card shadow p-4">
                    <h4>New Student?</h4>
                    <p>Create an account to attend examinations.</p>

                    <a href="student-register.jsp"
                       class="btn btn-dark">
                        Register
                    </a>
                </div>
            </div>

        </div>
    </div>

    <!-- Footer -->
    <footer class="text-center mt-5 p-3 bg-dark text-white">
        Online Examination System
    </footer>

</body>
</html>