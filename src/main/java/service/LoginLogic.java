package service;

import dao.UsersDAO;
import model.User;

public class LoginLogic {
	public User execute(User user) {
        UsersDAO dao = new UsersDAO();
        user = dao.findByLogin(user);
        return user;
    }
}

