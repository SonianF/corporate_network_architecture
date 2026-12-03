package org.example.service;

import org.example.model.User;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class UserService{

    @PersistenceContext
    private EntityManager em;

    public List<User> findAll() {
        return em.createQuery(
                "SELECT u FROM User u ORDER BY u.id",
                User.class).getResultList();
    }

    public User findById(Integer id) {
        return em.find(User.class, id);
    }

    public void create(User user) {
        em.persist(user);
    }

    public User update(User user) {
        return em.merge(user);
    }

    public void delete(Integer id) {
        User user = em.find(User.class, id);

        if (user != null) {
            em.remove(user);
        }
    }

}
