package ru.nail.springboot.project231tospringboot.dao;



import ru.nail.springboot.project231tospringboot.models.User;

import java.util.List;


public interface UserDAO {
    List<User> getAll();
    User getId(Long id);
    public void saveUser(User user);
    public void deleteUser(Long id);
    public void updateUser(User user);
}
