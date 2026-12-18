<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%
if (session.getAttribute("admin") == null) {
    response.sendRedirect("admin-login.jsp");
    return;
}
%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Admin Dashboard</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
</head>

<body class="bg-light">

<nav class="navbar navbar-dark bg-dark">
    <div class="container">
        <span class="navbar-brand">Admin Dashboard</span>
        <a href="LogoutServlet" class="btn btn-danger">Logout</a>
    </div>
</nav>

<div class="container mt-4">

    <h2 class="mb-4">Welcome Admin</h2>

    <% if ("added".equals(request.getParameter("exam"))) { %>
        <div class="alert alert-success">Exam added successfully!</div>
    <% } %>

    <% if ("failed".equals(request.getParameter("exam"))) { %>
        <div class="alert alert-danger">Unable to add exam.</div>
    <% } %>

    <% if ("added".equals(request.getParameter("question"))) { %>
        <div class="alert alert-success">Question added successfully!</div>
    <% } %>

    <% if ("failed".equals(request.getParameter("question"))) { %>
        <div class="alert alert-danger">Unable to add question.</div>
    <% } %>

    <div class="card shadow p-4 mb-4">
        <h4>Create Exam</h4>

        <form action="ExamServlet" method="post">

            <div class="mb-3">
                <label class="form-label">Exam Title</label>
                <input type="text" name="title" class="form-control" required>
            </div>

            <div class="mb-3">
                <label class="form-label">Duration (Minutes)</label>
                <input type="number" name="duration" class="form-control" min="1" required>
            </div>

            <button type="submit" class="btn btn-primary">Create Exam</button>

        </form>
    </div>

    <div class="card shadow p-4">
        <h4>Add MCQ Question</h4>

        <form action="QuestionServlet" method="post">

            <input type="hidden" name="action" value="add">

            <div class="mb-3">
                <label class="form-label">Exam ID</label>
                <input type="number" name="examId" class="form-control" required>
            </div>

            <div class="mb-3">
                <label class="form-label">Question</label>
                <textarea name="question" class="form-control" required></textarea>
            </div>

            <div class="mb-3">
                <label class="form-label">Option A</label>
                <input type="text" name="optionA" class="form-control" required>
            </div>

            <div class="mb-3">
                <label class="form-label">Option B</label>
                <input type="text" name="optionB" class="form-control" required>
            </div>

            <div class="mb-3">
                <label class="form-label">Option C</label>
                <input type="text" name="optionC" class="form-control" required>
            </div>

            <div class="mb-3">
                <label class="form-label">Option D</label>
                <input type="text" name="optionD" class="form-control" required>
            </div>

            <div class="mb-3">
                <label class="form-label">Correct Option</label>
                <select name="correctOption" class="form-select" required>
                    <option value="">Select Correct Option</option>
                    <option value="A">A</option>
                    <option value="B">B</option>
                    <option value="C">C</option>
                    <option value="D">D</option>
                </select>
            </div>

            <div class="mb-3">
                <label class="form-label">Marks</label>
                <input type="number" name="marks" value="1" min="1" class="form-control" required>
            </div>

            <button type="submit" class="btn btn-success">Add Question</button>

        </form>
    </div>

</div>

</body>
</html>