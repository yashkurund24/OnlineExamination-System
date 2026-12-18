package com.exam.servlet;

import java.io.IOException;
import java.util.ArrayList;

import com.exam.dao.ExamDAO;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/ExamServlet")
public class ExamServlet extends HttpServlet {

    // Display All Exams
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
                         throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null ||
            session.getAttribute("studentId") == null) {

            response.sendRedirect("student-login.jsp");
            return;
        }

        ExamDAO dao = new ExamDAO();

        ArrayList<String> exams = dao.getAllExams();

        request.setAttribute("exams", exams);

        request.getRequestDispatcher("student-exams.jsp")
               .forward(request, response);
    }


    // Add New Exam (Admin Only)
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
                          throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null ||
            session.getAttribute("admin") == null) {

            response.sendRedirect("admin-login.jsp");
            return;
        }

        try {

            String title = request.getParameter("title");

            int duration = Integer.parseInt(
                request.getParameter("duration")
            );

            ExamDAO dao = new ExamDAO();

            boolean status = dao.addExam(title, duration);

            if (status) {
                response.sendRedirect(
                    "admin-dashboard.jsp?exam=added"
                );
            } else {
                response.sendRedirect(
                    "admin-dashboard.jsp?exam=failed"
                );
            }

        } catch (Exception e) {
            e.printStackTrace();

            response.sendRedirect(
                "admin-dashboard.jsp?exam=failed"
            );
        }
    }
}