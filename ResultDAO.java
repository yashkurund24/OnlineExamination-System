package com.exam.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

import com.exam.connection.DBConnection;

public class ResultDAO {

    // Save Student Result
    public boolean saveResult(int studentId, int examId,
                              int score, int totalMarks) {

        boolean status = false;

        String sql = "INSERT INTO Results "
                + "(student_id, exam_id, score, total_marks) "
                + "VALUES (?, ?, ?, ?)";

        try {
            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, studentId);
            ps.setInt(2, examId);
            ps.setInt(3, score);
            ps.setInt(4, totalMarks);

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


    // Get Student Results
    public ArrayList<String> getStudentResults(int studentId) {

        ArrayList<String> results = new ArrayList<>();

        String sql = "SELECT Exam.exam_title, Results.score, "
                + "Results.total_marks "
                + "FROM Results "
                + "JOIN Exam ON Results.exam_id = Exam.exam_id "
                + "WHERE Results.student_id = ?";

        try {
            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, studentId);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                String result =
                        "Exam: " + rs.getString("exam_title")
                        + " | Score: " + rs.getInt("score")
                        + "/" + rs.getInt("total_marks");

                results.add(result);
            }

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return results;
    }
}