package com.exam.servlet;

import java.io.IOException;

import com.exam.dao.StudentDAO;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/StudentRegisterServlet")
public class StudentRegisterServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
                          throws ServletException, IOException {

        String name = request.getParameter("name");
        String email = request.getParameter("email");
        String password = request.getParameter("password");

        StudentDAO dao = new StudentDAO();

        boolean status = dao.registerStudent(
            name, email, password
        );

        if (status) {
            response.sendRedirect("student-login.jsp?registered=success");
        } else {
            response.sendRedirect("student-register.jsp?error=failed");
        }
    }
}