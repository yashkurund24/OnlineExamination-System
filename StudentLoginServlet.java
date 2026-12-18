package com.exam.servlet;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.exam.connection.DBConnection;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/StudentLoginServlet")
public class StudentLoginServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
                          throws ServletException, IOException {

        String email = request.getParameter("email");
        String password = request.getParameter("password");

        String sql = "SELECT student_id FROM Student "
                   + "WHERE email = ? AND password_hash = ?";

        try {
            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, email);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                int studentId = rs.getInt("student_id");

                HttpSession session = request.getSession();

                session.setAttribute("studentId", studentId);
                session.setAttribute("studentEmail", email);

                response.sendRedirect("ExamServlet");

            } else {
                response.sendRedirect(
                    "student-login.jsp?error=invalid"
                );
            }

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect(
                "student-login.jsp?error=failed"
            );
        }
    }
}

