package org.example.dao;

import org.example.model.User;

import java.util.List;

public interface UserDao {
    List<User> listUsers();

    void addUser(User user);

    void updateUser(User user);

    void deleteUser(Long id);

    User getUser(Long id);

}