package org.example.controller;


import jakarta.persistence.criteria.CriteriaBuilder;
import org.example.model.Artist;
import org.example.model.Playlist;
import org.example.model.Track;
import org.example.service.ArtistService;
import org.example.service.TrackService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;


@Controller
public class TrackController {

    private final TrackService trackService;
    private  final ArtistService artistService;

    public TrackController(TrackService trackService, ArtistService artistService) {
        this.trackService = trackService;
        this.artistService = artistService;
    }

    @GetMapping("/tracks")
    public String list(Model model) {
        model.addAttribute("tracks", trackService.findAll());
        model.addAttribute("artists", artistService.findAll());
        return "tracks";
    }

    @PostMapping("/tracks")
    public String create(@ModelAttribute Track track,
                         @RequestParam Integer artistId) {
        trackService.create(track, artistId);
        return "redirect:/tracks";
    }

    @PostMapping("/tracks/{id}")
    public String update(@PathVariable Integer id,
                         @ModelAttribute Track track,
                         @RequestParam Integer artistId) {

        track.setId(id);
        trackService.update(track, artistId);

        return "redirect:/tracks";
    }
    @PostMapping("/tracks/{id}/delete")
    public String delete(@PathVariable Integer id){
        trackService.delete(id);
        return "redirect:/tracks";
    }


}
