package com.exam.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

import com.exam.connection.DBConnection;

public class ExamDAO {

    // Add New Exam
    public boolean addExam(String title, int duration) {

        boolean status = false;

        String sql = "INSERT INTO Exam (exam_title, duration_minutes) VALUES (?, ?)";

        try {
            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, title);
            ps.setInt(2, duration);

            int result = ps.executeUpdate();

            if (result > 0) {
                status = true;
            }

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return status;
    }


    // Display All Exams
    public ArrayList<String> getAllExams() {

        ArrayList<String> exams = new ArrayList<>();

        String sql = "SELECT exam_id, exam_title FROM Exam";

        try {
            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                exams.add(
                    rs.getInt("exam_id") + " - " +
                    rs.getString("exam_title")
                );
            }

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return exams;
    }
}