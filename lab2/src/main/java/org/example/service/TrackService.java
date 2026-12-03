
package org.example.service;

import org.example.model.Artist;
import org.example.model.Playlist;
import org.example.model.Track;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.example.model.User;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class TrackService {
    @PersistenceContext
    private EntityManager em;

    public List<Track> findAll() {
        return em.createQuery(
                "SELECT t FROM Track t ORDER BY t.id", Track.class
        ).getResultList();
    }

    public Track findById(Integer id) {
        return em.find(Track.class, id);
    }

    public void create(Track track, Integer artistId) {

        Artist artist = em.find(Artist.class, artistId);

        if (artist != null) {
            track.setArtist(artist);
            em.persist(track);
        }
    }

    public void update(Track track, Integer artistId) {

        Track existingTrack = em.find(Track.class, track.getId());
        Artist artist = em.find(Artist.class, artistId);

        if (existingTrack != null && artist != null) {
            existingTrack.setTitle(track.getTitle());
            existingTrack.setArtist(artist);
            existingTrack.setDurationSec(track.getDurationSec());
            existingTrack.setPlayCount(track.getPlayCount());
        }
    }

    public void delete (Integer id) {
        Track track = em.find(Track.class, id);
        if(track!= null) {
            for (var playlist : track.getPlaylists()) {
                playlist.getTracks().remove(track);
            }

            em.remove(track);
        }
    }

    public List<Track> findByArtist(Integer artistId) {
        return em.createQuery(
                        "SELECT t FROM Track t WHERE t.artist.id = :artistId",
                        Track.class
                )
                .setParameter("artistId", artistId)
                .getResultList();
    }

}