<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ page import="java.util.ArrayList" %>
<%@ page import="java.util.HashMap" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Attend Examination</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
</head>

<body class="bg-light">

<nav class="navbar navbar-dark bg-dark">
    <div class="container">
        <span class="navbar-brand">Online Examination</span>
    </div>
</nav>

<div class="container mt-4">

    <h2 class="mb-4">Answer the Questions</h2>

    <%
    ArrayList<HashMap<String, Object>> questions =
        (ArrayList<HashMap<String, Object>>) request.getAttribute("questions");

    Integer examId = (Integer) request.getAttribute("examId");
    %>

    <form action="QuestionServlet" method="post">

        <input type="hidden" name="action" value="submit">
        <input type="hidden" name="examId" value="<%= examId %>">

        <%
        if (questions != null && !questions.isEmpty()) {
            int count = 1;

            for (HashMap<String, Object> q : questions) {
                int questionId = (Integer) q.get("question_id");
        %>

            <div class="card shadow p-4 mb-3">

                <h5>
                    Q<%= count++ %>. <%= q.get("question_text") %>
                </h5>

                <div class="form-check mt-2">
                    <input class="form-check-input" type="radio"
                           name="q_<%= questionId %>" value="A">
                    <label class="form-check-label">
                        A. <%= q.get("option_a") %>
                    </label>
                </div>

                <div class="form-check">
                    <input class="form-check-input" type="radio"
                           name="q_<%= questionId %>" value="B">
                    <label class="form-check-label">
                        B. <%= q.get("option_b") %>
                    </label>
                </div>

                <div class="form-check">
                    <input class="form-check-input" type="radio"
                           name="q_<%= questionId %>" value="C">
                    <label class="form-check-label">
                        C. <%= q.get("option_c") %>
                    </label>
                </div>

                <div class="form-check">
                    <input class="form-check-input" type="radio"
                           name="q_<%= questionId %>" value="D">
                    <label class="form-check-label">
                        D. <%= q.get("option_d") %>
                    </label>
                </div>

            </div>

        <%
            }
        } else {
        %>

            <div class="alert alert-info">
                No questions available for this examination.
            </div>

        <%
        }
        %>

        <% if (questions != null && !questions.isEmpty()) { %>
            <button type="submit" class="btn btn-success mb-4">
                Submit Examination
            </button>
        <% } %>

    </form>

</div>

</body>
</html>