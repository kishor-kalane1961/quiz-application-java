package dao;

import db.DBConnection;
import model.User;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class UserDAO {

    // =========================================================
    // LOGIN
    // =========================================================

    public User login(String email, String password) throws Exception {

        Connection con = DBConnection.getConnection();

        String sql =
                "SELECT * FROM users WHERE email=? AND password=?";

        PreparedStatement ps = con.prepareStatement(sql);

        ps.setString(1, email);
        ps.setString(2, password);

        ResultSet rs = ps.executeQuery();

        if (rs.next()) {

            User user = new User();

            user.id = rs.getInt("user_id");
            user.name = rs.getString("name");
            user.email = rs.getString("email");
            user.password = rs.getString("password");
            user.role = rs.getString("role");

            return user;
        }

        return null;
    }

    // =========================================================
    // REGISTER
    // =========================================================

    public void register(User user) throws Exception {

        Connection con = DBConnection.getConnection();

        String sql =
                "INSERT INTO users(name, email, password, role) " +
                        "VALUES (?, ?, ?, ?)";

        PreparedStatement ps =
                con.prepareStatement(sql);

        ps.setString(1, user.name);
        ps.setString(2, user.email);
        ps.setString(3, user.password);
        ps.setString(4, user.role);

        ps.executeUpdate();
    }
}