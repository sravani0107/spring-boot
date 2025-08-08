package com.brainbite;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.*;

@WebServlet("/quiz")
public class QuizServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        resp.setContentType("text/html");
        PrintWriter out = resp.getWriter();

        out.println("<html><head><title>BrainBite Quiz</title></head><body>");
        out.println("<h2>BrainBite Quiz Questions</h2>");

        try (Connection conn = DBConnection.getConnection()) {
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT question_text, option1, option2, option3, option4 FROM questions");

            while (rs.next()) {
                String question = rs.getString("question_text");
                String o1 = rs.getString("option1");
                String o2 = rs.getString("option2");
                String o3 = rs.getString("option3");
                String o4 = rs.getString("option4");

                out.println("<p><b>" + question + "</b><br>");
                out.println("1. " + o1 + "<br>");
                out.println("2. " + o2 + "<br>");
                out.println("3. " + o3 + "<br>");
                out.println("4. " + o4 + "</p>");
            }

        } catch (SQLException e) {
            out.println("<p>Error loading questions: " + e.getMessage() + "</p>");
        }

        out.println("</body></html>");
    }
}
