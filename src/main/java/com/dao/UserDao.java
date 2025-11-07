package com.dao;



import java.util.List;
import com.model.User;

public interface UserDao {
    Integer addUser(User user);
    Integer updateUser(User user);
    Integer deleteUser(int id);
    User getById(int id);
    List<User> users();
    User getUserByEmailAndPass(String email, String password);
    User getUserByEmail(String email);

    List<User> getAllUsers();
}

