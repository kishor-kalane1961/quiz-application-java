package service;

import dao.UserDAO;
import model.User;

public class AuthService {

    public User login(String email, String password) throws Exception {
        UserDAO dao = new UserDAO();
        return dao.login(email, password);
    }
}