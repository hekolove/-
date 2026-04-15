// src/main/java/org/example/service/AuthenticationService.java
package org.example.service;


import org.example.dao.UserDAO;
import org.example.entity.User;

public class AuthenticationService {
    private UserDAO userDAO;

    public AuthenticationService() {
        this.userDAO = UserDAO.getInstance();
    }

    public User login(String id, String password) {
        if (userDAO.validateUser(id, password)) {
            return userDAO.getUserById(id);
        }
        return null;
    }

    public boolean register(User user) {
        return userDAO.addUser(user);
    }
}