package ru.nail.springboot.project231tospringboot.service;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.nail.springboot.project231tospringboot.dao.UserDAO;
import ru.nail.springboot.project231tospringboot.models.User;

import java.util.List;

@Service
public class UserServiceImpl implements UserService, UserDetailsService {

    private final UserDAO userDAO;
    private final PasswordEncoder passwordEncoder;

    public UserServiceImpl(UserDAO userDAO, PasswordEncoder passwordEncoder) {
        this.userDAO = userDAO;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public List<User> getAll() {
        return userDAO.getAll();
    }

    @Override
    public User getId(Long id) {
        return userDAO.getId(id);
    }

    @Override
    public User getByUsername(String username) {
        return userDAO.getByUsername(username);
    }

    @Override
    @Transactional
    public void saveUser(User user) {
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        userDAO.saveUser(user);
    }

    @Override
    @Transactional
    public void saveOrUpdate(User user) {
        if (user.getId() == null) {
            saveUser(user);
        } else {
            updateUser(user);
        }
    }

    @Override
    @Transactional
    public void deleteUser(Long id) {
        userDAO.deleteUser(id);
    }

    @Override
    @Transactional
    public void updateUser(User user) {
        User oldUser = userDAO.getId(user.getId());
        if (oldUser == null) {
            return;
        }
        oldUser.setName(user.getName());
        oldUser.setSurname(user.getSurname());
        oldUser.setUsername(user.getUsername());
        oldUser.setRoles(user.getRoles());

        if (user.getPassword() != null
                && !user.getPassword().isBlank()) {
            oldUser.setPassword(passwordEncoder.encode(user.getPassword()));
        }
        userDAO.updateUser(oldUser);
    }

    @Override
    public UserDetails loadUserByUsername(String username)
            throws UsernameNotFoundException {
        User user = userDAO.getByUsername(username);
        if (user == null) {
            throw new UsernameNotFoundException(
                    "Пользователь не найден: " + username
            );
        }

        return user;
    }
}
