package in.com.service;


import org.springframework.stereotype.Service;

import in.com.dao.userDao;
import in.com.model.user;

@Service
public class UserService {

    private final userDao userDao;

    public UserService(userDao userDao) {
        this.userDao = userDao;
    }

    
    public String registerUser(user user) {

        if (userDao.existsUser(user.getUsername(), user.getEmail())) {
            return "Username or Email already exists!";
        }

        user.setRole("USER");

        int result = userDao.registerUser(user);

        if (result > 0) {
            return "Registration successful!";
        }

        return "Registration failed!";
    }

    
    public user loginUser(String username, String password) {

        user existingUser = userDao.findByUsername(username);

        if (existingUser == null) {
            return null;
        }

        if (existingUser.getPasswordHash().equals(password)) {
            return existingUser;
        }

        return null;
    }
}
