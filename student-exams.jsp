<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ page import="java.util.ArrayList" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Available Exams</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
</head>

<body class="bg-light">

<nav class="navbar navbar-dark bg-dark">
    <div class="container">
        <span class="navbar-brand">Available Exams</span>
        <a href="LogoutServlet" class="btn btn-danger">Logout</a>
    </div>
</nav>

<div class="container mt-5">

    <h2 class="mb-4">Select Your Examination</h2>

    <%
    ArrayList<String> exams = (ArrayList<String>) request.getAttribute("exams");

    if (exams != null && !exams.isEmpty()) {
        for (String exam : exams) {
            String[] parts = exam.split(" - ", 2);
            String examId = parts[0];
            String examTitle = parts.length > 1 ? parts[1] : "";
    %>

        <div class="card shadow p-3 mb-3">
            <div class="d-flex justify-content-between align-items-center">
                <h5><%= examTitle %></h5>

                <a href="QuestionServlet?examId=<%= examId %>"
                   class="btn btn-primary">
                    Attend Exam
                </a>
            </div>
        </div>

    <%
        }
    } else {
    %>

        <div class="alert alert-info">No examinations available.</div>

    <%
    }
    %>

</div>

</body>
</html>