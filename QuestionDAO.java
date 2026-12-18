package com.exam.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

import com.exam.connection.DBConnection;

public class QuestionDAO {

    // Add MCQ Question
    public boolean addQuestion(
            int examId,
            String question,
            String optionA,
            String optionB,
            String optionC,
            String optionD,
            String correctOption,
            int marks) {

        boolean status = false;

        String sql = "INSERT INTO Questions "
                + "(exam_id, question_text, option_a, option_b, "
                + "option_c, option_d, correct_option, marks) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

        try {
            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, examId);
            ps.setString(2, question);
            ps.setString(3, optionA);
            ps.setString(4, optionB);
            ps.setString(5, optionC);
            ps.setString(6, optionD);
            ps.setString(7, correctOption.toUpperCase());
            ps.setInt(8, marks);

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


    // Get Questions for an Exam
    public ArrayList<String> getQuestionsByExam(int examId) {

        ArrayList<String> questions = new ArrayList<>();

        String sql = "SELECT question_id, question_text, "
                + "option_a, option_b, option_c, option_d, marks "
                + "FROM Questions WHERE exam_id = ?";

        try {
            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, examId);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                String question =
                        rs.getInt("question_id") + " - "
                        + rs.getString("question_text")
                        + " | A: " + rs.getString("option_a")
                        + " | B: " + rs.getString("option_b")
                        + " | C: " + rs.getString("option_c")
                        + " | D: " + rs.getString("option_d");

                questions.add(question);
            }

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return questions;
    }
}