package com.exam.servlet;

import java.io.IOException;
import java.util.ArrayList;

import com.exam.dao.ResultDAO;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/ResultServlet")
public class ResultServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
                         throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null ||
            session.getAttribute("studentId") == null) {

            response.sendRedirect("student-login.jsp");
            return;
        }

        int studentId = (Integer)
            session.getAttribute("studentId");

        ResultDAO dao = new ResultDAO();

        ArrayList<String> results =
            dao.getStudentResults(studentId);

        request.setAttribute("results", results);

        request.getRequestDispatcher("student-results.jsp")
               .forward(request, response);
    }
}