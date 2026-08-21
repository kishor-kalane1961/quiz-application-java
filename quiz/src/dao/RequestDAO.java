package dao;

import db.DBConnection;
import java.sql.*;

public class RequestDAO {

    // USER sends request
    public void requestQuiz(int userId, int quizId) throws Exception {
        Connection con = DBConnection.getConnection();

        String sql = "INSERT INTO quiz_requests(user_id, quiz_id, status) VALUES (?, ?, 'PENDING')";
        PreparedStatement ps = con.prepareStatement(sql);

        ps.setInt(1, userId);
        ps.setInt(2, quizId);

        ps.executeUpdate();
        System.out.println("Request sent!");
    }
    public boolean hasPendingRequest(int userId, int quizId) throws Exception {
        Connection con = DBConnection.getConnection();

        String sql = "SELECT * FROM quiz_requests WHERE user_id=? AND quiz_id=? AND status='PENDING'";
        PreparedStatement ps = con.prepareStatement(sql);

        ps.setInt(1, userId);
        ps.setInt(2, quizId);

        ResultSet rs = ps.executeQuery();

        return rs.next();
    }

    // ADMIN approves request
    public void approveRequest(int requestId) throws Exception {
        Connection con = DBConnection.getConnection();

        String sql = "UPDATE quiz_requests SET status='APPROVED' " +
                "WHERE request_id=? AND status='PENDING'";

        PreparedStatement ps = con.prepareStatement(sql);
        ps.setInt(1, requestId);

        int rows = ps.executeUpdate();

        if (rows > 0) {
            System.out.println("✅ Request approved successfully!");
        } else {
            System.out.println("❌ Invalid or already approved request!");
        }
    }

    // CHECK permission
    public boolean isApproved(int userId, int quizId) throws Exception {
        Connection con = DBConnection.getConnection();

        String sql = "SELECT status FROM quiz_requests " +
                "WHERE user_id=? AND quiz_id=? " +
                "ORDER BY request_id DESC LIMIT 1";

        PreparedStatement ps = con.prepareStatement(sql);

        ps.setInt(1, userId);
        ps.setInt(2, quizId);

        ResultSet rs = ps.executeQuery();

        if(rs.next()){
            return rs.getString("status").equalsIgnoreCase("APPROVED");
        }

        return false;
    }
    public void viewRequests() throws Exception {
        Connection con = DBConnection.getConnection();

        String sql = "SELECT * FROM quiz_requests WHERE status='PENDING'";
        Statement st = con.createStatement();

        ResultSet rs = st.executeQuery(sql);

        System.out.println("\n--- PENDING REQUESTS ---");

        boolean found = false;

        while (rs.next()) {
            found = true;

            System.out.println(
                    "Request ID: " + rs.getInt("request_id") +
                            " | User ID: " + rs.getInt("user_id") +
                            " | Quiz ID: " + rs.getInt("quiz_id")
            );
        }

        if (!found) {
            System.out.println("No pending requests!");
        }
    }
}