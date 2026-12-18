<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Student Login</title>

    <meta name="viewport" content="width=device-width, initial-scale=1">

    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css"
          rel="stylesheet">
</head>

<body class="bg-light">

    <nav class="navbar navbar-dark bg-dark">
        <div class="container">
            <a class="navbar-brand" href="index.jsp">
                Online Examination System
            </a>
        </div>
    </nav>

    <div class="container mt-5">

        <div class="row justify-content-center">
            <div class="col-md-5">

                <div class="card shadow p-4">

                    <h3 class="text-center mb-4">Student Login</h3>

                    <% if ("invalid".equals(request.getParameter("error"))) { %>
                        <div class="alert alert-danger">
                            Invalid email or password!
                        </div>
                    <% } %>

                    <form action="StudentLoginServlet" method="post">

                        <div class="mb-3">
                            <label class="form-label">Email</label>
                            <input type="email" name="email"
                                   class="form-control"
                                   placeholder="Enter your email" required>
                        </div>

                        <div class="mb-3">
                            <label class="form-label">Password</label>
                            <input type="password" name="password"
                                   class="form-control"
                                   placeholder="Enter your password" required>
                        </div>

                        <button type="submit"
                                class="btn btn-success w-100">
                            Login
                        </button>

                    </form>

                    <p class="text-center mt-3 mb-1">
                        Don't have an account?
                        <a href="student-register.jsp">Register here</a>
                    </p>

                    <div class="text-center mt-2">
                        <a href="index.jsp">Back to Home</a>
                    </div>

                </div>

            </div>
        </div>

    </div>

</body>
</html>