package ru.nail.springboot.project231tospringboot.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.nail.springboot.project231tospringboot.dao.UserDAO;
import ru.nail.springboot.project231tospringboot.dao.UserDAOImpl;
import ru.nail.springboot.project231tospringboot.models.User;


import java.util.List;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    UserDAO userDAO = new UserDAOImpl();

    @Transactional
    @Override
    public List<User> getAll() {
        return userDAO.getAll();
    }

    @Transactional
    @Override
    public User getId (Long id) { return userDAO.getId(id);}

    @Transactional
    @Override
    public void saveUser (User user) {userDAO.saveUser(user);}

    @Transactional
    @Override
    public void deleteUser (Long id) {userDAO.deleteUser(id);}


    @Transactional
    @Override
    public void updateUser (User user) {userDAO.updateUser(user);}

}