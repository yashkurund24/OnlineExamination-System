package com.exam.servlet;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

import com.exam.connection.DBConnection;
import com.exam.dao.QuestionDAO;
import com.exam.dao.ResultDAO;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/QuestionServlet")
public class QuestionServlet extends HttpServlet {

    // Display MCQ Questions
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
                         throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null ||
            session.getAttribute("studentId") == null) {

            response.sendRedirect("student-login.jsp");
            return;
        }

        try {

            int examId = Integer.parseInt(
                request.getParameter("examId")
            );

            ArrayList<Map<String, Object>> questions =
                new ArrayList<>();

            String sql = "SELECT question_id, question_text, "
                       + "option_a, option_b, option_c, option_d "
                       + "FROM Questions WHERE exam_id = ?";

            try (Connection con = DBConnection.getConnection();
                 PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setInt(1, examId);

                try (ResultSet rs = ps.executeQuery()) {

                    while (rs.next()) {

                        Map<String, Object> q = new HashMap<>();

                        q.put("question_id",
                              rs.getInt("question_id"));

                        q.put("question_text",
                              rs.getString("question_text"));

                        q.put("option_a",
                              rs.getString("option_a"));

                        q.put("option_b",
                              rs.getString("option_b"));

                        q.put("option_c",
                              rs.getString("option_c"));

                        q.put("option_d",
                              rs.getString("option_d"));

                        questions.add(q);
                    }
                }
            }

            request.setAttribute("questions", questions);
            request.setAttribute("examId", examId);

            request.getRequestDispatcher("take-exam.jsp")
                   .forward(request, response);

        } catch (Exception e) {
            e.printStackTrace();

            response.sendRedirect("ExamServlet");
        }
    }


    // Add Question or Submit Exam
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
                          throws ServletException, IOException {

        String action = request.getParameter("action");

        // Admin adds MCQ question
        if ("add".equals(action)) {

            HttpSession adminSession =
                request.getSession(false);

            if (adminSession == null ||
                adminSession.getAttribute("admin") == null) {

                response.sendRedirect("admin-login.jsp");
                return;
            }

            try {

                int examId = Integer.parseInt(
                    request.getParameter("examId")
                );

                String question =
                    request.getParameter("question");

                String optionA =
                    request.getParameter("optionA");

                String optionB =
                    request.getParameter("optionB");

                String optionC =
                    request.getParameter("optionC");

                String optionD =
                    request.getParameter("optionD");

                String correctOption =
                    request.getParameter("correctOption");

                int marks = Integer.parseInt(
                    request.getParameter("marks")
                );

                QuestionDAO dao = new QuestionDAO();

                boolean status = dao.addQuestion(
                    examId, question, optionA, optionB,
                    optionC, optionD, correctOption, marks
                );

                if (status) {
                    response.sendRedirect(
                        "admin-dashboard.jsp?question=added"
                    );
                } else {
                    response.sendRedirect(
                        "admin-dashboard.jsp?question=failed"
                    );
                }

            } catch (Exception e) {
                e.printStackTrace();

                response.sendRedirect(
                    "admin-dashboard.jsp?question=failed"
                );
            }

            return;
        }


        // Student submits MCQ exam
        HttpSession session = request.getSession(false);

        if (session == null ||
            session.getAttribute("studentId") == null) {

            response.sendRedirect("student-login.jsp");
            return;
        }

        try {

            int studentId = (Integer)
                session.getAttribute("studentId");

            int examId = Integer.parseInt(
                request.getParameter("examId")
            );

            int score = 0;
            int totalMarks = 0;

            String sql = "SELECT question_id, correct_option, marks "
                       + "FROM Questions WHERE exam_id = ?";

            try (Connection con = DBConnection.getConnection();
                 PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setInt(1, examId);

                try (ResultSet rs = ps.executeQuery()) {

                    while (rs.next()) {

                        int questionId =
                            rs.getInt("question_id");

                        String correctOption =
                            rs.getString("correct_option");

                        int marks = rs.getInt("marks");

                        totalMarks += marks;

                        String selectedOption =
                            request.getParameter("q_" + questionId);

                        if (selectedOption != null &&
                            selectedOption.equalsIgnoreCase(
                                correctOption)) {

                            score += marks;
                        }
                    }
                }
            }

            ResultDAO resultDAO = new ResultDAO();

            boolean saved = resultDAO.saveResult(
                studentId, examId, score, totalMarks
            );

            if (saved) {

                response.sendRedirect("ResultServlet");

            } else {

                response.sendRedirect(
                    "ExamServlet?error=result"
                );
            }

        } catch (Exception e) {
            e.printStackTrace();

            response.sendRedirect(
                "ExamServlet?error=failed"
            );
        }
    }
}