package dao;

import db.DBConnection;
import java.sql.*;

public class AttemptDAO {

    public void saveAttempt(int userId, int quizId, int score) throws Exception {
        Connection con = DBConnection.getConnection();

        String sql = "INSERT INTO quiz_attempt(user_id, quiz_id, score) VALUES (?,?,?)";
        PreparedStatement ps = con.prepareStatement(sql);

        ps.setInt(1, userId);
        ps.setInt(2, quizId);
        ps.setInt(3, score);

        ps.executeUpdate();
    }
    public void viewAttempts(int userId) throws Exception {
        Connection con = DBConnection.getConnection();

        String sql = "SELECT * FROM quiz_attempt WHERE user_id=?";
        PreparedStatement ps = con.prepareStatement(sql);

        ps.setInt(1, userId);

        ResultSet rs = ps.executeQuery();

        System.out.println("\n--- YOUR ATTEMPTS ---");

        while(rs.next()){
            System.out.println(
                    "Quiz ID: " + rs.getInt("quiz_id") +
                            " | Score: " + rs.getInt("score") +
                            " | Date: " + rs.getTimestamp("attempt_date")
            );
        }
    }
    public void viewLeaderboard(int quizId) throws Exception {
        Connection con = DBConnection.getConnection();

        String sql = "SELECT user_id, MAX(score) AS best_score " +
                "FROM quiz_attempt WHERE quiz_id=? " +
                "GROUP BY user_id ORDER BY best_score DESC";

        PreparedStatement ps = con.prepareStatement(sql);
        ps.setInt(1, quizId);

        ResultSet rs = ps.executeQuery();

        System.out.println("\n🏆 LEADERBOARD (Quiz ID: " + quizId + ")");

        int rank = 1;

        while(rs.next()){
            System.out.println(
                    rank + ". User ID: " + rs.getInt("user_id") +
                            " | Score: " + rs.getInt("best_score")
            );
            rank++;
        }

        if(rank == 1){
            System.out.println("No attempts yet!");
        }
    }
}