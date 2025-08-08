package com.brainbite;

import java.util.*;
import java.sql.*;

public class QuizApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Question> questions = new ArrayList<>();

        try (Connection conn = DBConnection.getConnection()) {
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT question_text, option1, option2, option3, option4, correct_option FROM questions");

            while (rs.next()) {
                String qText = rs.getString("question_text");
                String[] options = {
                        rs.getString("option1"),
                        rs.getString("option2"),
                        rs.getString("option3"),
                        rs.getString("option4")
                };
                int correctOption = rs.getInt("correct_option");
                questions.add(new Question(qText, options, correctOption));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        int score = 0;
        for (Question q : questions) {
            q.displayQuestion();
            System.out.print("Your answer: ");
            int ans = sc.nextInt();
            if (q.isCorrect(ans)) {
                System.out.println("Correct!");
                score++;
            } else {
                System.out.println("Incorrect.");
            }
        }

        System.out.println("You scored: " + score + "/" + questions.size());
    }
}
