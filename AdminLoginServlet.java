package com.exam.servlet;

import java.io.IOException;

import com.exam.dao.AdminDAO;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/AdminLoginServlet")
public class AdminLoginServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
                          throws ServletException, IOException {

        String username = request.getParameter("username");
        String password = request.getParameter("password");

        AdminDAO dao = new AdminDAO();

        boolean status = dao.login(username, password);

        if (status) {

            HttpSession session = request.getSession();

            session.setAttribute("admin", username);

            response.sendRedirect("admin-dashboard.jsp");

        } else {

            response.sendRedirect("admin-login.jsp?error=invalid");
        }
    }
}