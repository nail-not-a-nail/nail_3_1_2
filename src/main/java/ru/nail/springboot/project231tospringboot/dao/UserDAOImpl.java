package ru.nail.springboot.project231tospringboot.dao;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;
import ru.nail.springboot.project231tospringboot.models.User;


import java.util.List;

@Repository
@Transactional
public class UserDAOImpl implements UserDAO{

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public List<User> getAll() {
        return entityManager.createQuery("select u from User u", User.class).getResultList();
    }

    @Override
    public User getId (Long id) {
        return entityManager.find(User.class, id);
    }
    @Override
    public void saveUser (User user) {
        entityManager.persist(user);
    }

    @Override
    public void deleteUser (Long id) {
        User user = getId(id);
        entityManager.remove(user);
    }

    @Override
    public void updateUser (User user) {
        entityManager.merge(user);
    }

}
