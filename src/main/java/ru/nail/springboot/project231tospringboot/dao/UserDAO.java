package ru.nail.springboot.project231tospringboot.dao;



import ru.nail.springboot.project231tospringboot.models.User;

import java.util.List;


public interface UserDAO {
    List<User> getAll();
    User getId(Long id);
    void saveUser(User user);
    void deleteUser(Long id);
    void updateUser(User user);
}
