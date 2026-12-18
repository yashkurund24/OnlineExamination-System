<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ page import="java.util.ArrayList" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Student Results</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
</head>

<body class="bg-light">

<nav class="navbar navbar-dark bg-dark">
    <div class="container">
        <span class="navbar-brand">Examination Results</span>
        <a href="LogoutServlet" class="btn btn-danger">Logout</a>
    </div>
</nav>

<div class="container mt-5">

    <h2 class="mb-4">My Results</h2>

    <div class="card shadow p-4">

        <%
        ArrayList<String> results =
            (ArrayList<String>) request.getAttribute("results");

        if (results != null && !results.isEmpty()) {
            for (String result : results) {
        %>

            <div class="alert alert-success">
                <%= result %>
            </div>

        <%
            }
        } else {
        %>

            <div class="alert alert-info">
                No examination results available.
            </div>

        <%
        }
        %>

        <a href="ExamServlet" class="btn btn-primary">
            Back to Exams
        </a>

    </div>

</div>

</body>
</html>