package dao;

import db.DBConnection;
import java.sql.*;
import db.DBConnection;
import model.Quiz;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class QuizDAO {

    public void createQuiz(String name, int adminId, int timeLimit) throws Exception {

        Connection con = DBConnection.getConnection();

        String sql = "INSERT INTO quiz(quiz_name, created_by, time_limit) VALUES (?,?,?)";
        PreparedStatement ps = con.prepareStatement(sql);

        ps.setString(1, name);
        ps.setInt(2, adminId);
        ps.setInt(3, timeLimit);

        ps.executeUpdate();

        System.out.println("Quiz created with time limit!");
    }
    public int getQuizTime(int quizId) throws Exception {
        Connection con = DBConnection.getConnection();

        String sql = "SELECT time_limit FROM quiz WHERE quiz_id=?";
        PreparedStatement ps = con.prepareStatement(sql);

        ps.setInt(1, quizId);

        ResultSet rs = ps.executeQuery();

        if(rs.next()){
            return rs.getInt("time_limit");
        }

        return 30; // default fallback
    }
    public void viewQuizzes() throws Exception {
        Connection con = DBConnection.getConnection();

        String sql = "SELECT * FROM quiz";
        Statement st = con.createStatement();

        ResultSet rs = st.executeQuery(sql);

        while(rs.next()){
            System.out.println(rs.getInt("quiz_id") + " - " + rs.getString("quiz_name"));
        }
    }
    public void deleteQuiz(int quizId) throws Exception {
        Connection con = DBConnection.getConnection();

        // delete dependent data first
        PreparedStatement ps1 = con.prepareStatement("DELETE FROM questions WHERE quiz_id=?");
        ps1.setInt(1, quizId);
        ps1.executeUpdate();

        PreparedStatement ps2 = con.prepareStatement("DELETE FROM quiz_requests WHERE quiz_id=?");
        ps2.setInt(1, quizId);
        ps2.executeUpdate();

        PreparedStatement ps3 = con.prepareStatement("DELETE FROM quiz_attempt WHERE quiz_id=?");
        ps3.setInt(1, quizId);
        ps3.executeUpdate();

        // finally delete quiz
        PreparedStatement ps4 = con.prepareStatement("DELETE FROM quiz WHERE quiz_id=?");
        ps4.setInt(1, quizId);

        int rows = ps4.executeUpdate();

        if(rows > 0){
            System.out.println("✅ Quiz deleted successfully!");
        } else {
            System.out.println("❌ Invalid Quiz ID!");
        }
    }
    public List<Quiz> getAllQuizzes() throws Exception {

        Connection con = DBConnection.getConnection();

        String sql = "SELECT * FROM quiz";

        Statement st = con.createStatement();

        ResultSet rs = st.executeQuery(sql);

        List<Quiz> list = new ArrayList<>();

        while(rs.next()){

            Quiz q = new Quiz();

            q.id = rs.getInt("quiz_id");

            q.name = rs.getString("quiz_name");

            list.add(q);
        }

        return list;
    }
}
