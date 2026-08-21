package dao;

import db.DBConnection;
import model.Question;
import java.util.Collections;
import java.sql.*;
import java.util.*;

public class QuestionDAO {

    // 🔷 ADD QUESTION
    public void addQuestion(int quizId, Question q) throws Exception {

        Connection con = DBConnection.getConnection();

        String sql = "INSERT INTO questions " +
                "(quiz_id, question_text, option_a, option_b, option_c, option_d, correct_option, explanation) " +
                "VALUES (?,?,?,?,?,?,?,?)";

        PreparedStatement ps = con.prepareStatement(sql);

        ps.setInt(1, quizId);
        ps.setString(2, q.text);
        ps.setString(3, q.a);
        ps.setString(4, q.b);
        ps.setString(5, q.c);
        ps.setString(6, q.d);
        ps.setString(7, q.correct);
        ps.setString(8, q.explanation);

        ps.executeUpdate();

        System.out.println("Question added!");
    }

    // 🔷 DELETE QUESTION
    public void deleteQuestion(int questionId) throws Exception {
        Connection con = DBConnection.getConnection();

        String sql = "DELETE FROM questions WHERE question_id=?";
        PreparedStatement ps = con.prepareStatement(sql);

        ps.setInt(1, questionId);

        int rows = ps.executeUpdate();

        if(rows > 0){
            System.out.println("Question deleted!");
        } else {
            System.out.println("Invalid Question ID!");
        }
    }

    // 🔷 FETCH QUESTIONS FOR QUIZ (IMPORTANT)
    public List<Question> getQuestionsByQuiz(int quizId) throws Exception {

        Connection con = DBConnection.getConnection();

        String sql = "SELECT * FROM questions WHERE quiz_id=?";
        PreparedStatement ps = con.prepareStatement(sql);

        ps.setInt(1, quizId);

        ResultSet rs = ps.executeQuery();

        List<Question> list = new ArrayList<>();

        while(rs.next()){
            Question q = new Question();
            q.id = rs.getInt("question_id");
            q.text = rs.getString("question_text");
            q.a = rs.getString("option_a");
            q.b = rs.getString("option_b");
            q.c = rs.getString("option_c");
            q.d = rs.getString("option_d");
            q.correct = rs.getString("correct_option");
            q.explanation = rs.getString("explanation");

            list.add(q);
        }
        Collections.shuffle(list);
        return list;
    }
}