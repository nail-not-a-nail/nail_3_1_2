package ru.nail.springboot.project231tospringboot.service;


import ru.nail.springboot.project231tospringboot.models.User;

import java.util.List;

public interface UserService {
    List<User> getAll();
    public User getId(Long id);
    public void saveUser(User user);
    public void deleteUser(Long id);
    public void updateUser(User user);
}
