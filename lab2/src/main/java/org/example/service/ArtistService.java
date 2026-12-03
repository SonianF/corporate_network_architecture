
package org.example.service;

import org.example.model.Artist;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
@Transactional
public class ArtistService {

    @PersistenceContext
    private EntityManager em;

    public List<Artist> findAll() {
        return em.createQuery(
                "SELECT a FROM Artist a ORDER BY a.id",
                Artist.class
        ).getResultList();
    }

    public Artist findById(Integer id) {
        return em.find(Artist.class, id);
    }

    public void create(Artist artist) {
        em.persist(artist);
    }

    public Artist update(Artist artist) {
        return em.merge(artist);
    }

    public void delete(Integer id) {
        Artist artist = em.find(Artist.class, id);

        if (artist != null) {
            em.remove(artist);
        }
    }
}
