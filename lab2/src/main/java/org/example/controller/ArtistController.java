
package org.example.controller;

import org.example.model.Artist;
import org.example.service.ArtistService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class ArtistController {

    private final ArtistService artistService;

    public ArtistController(ArtistService artistService) {
        this.artistService = artistService;
    }

    @GetMapping("/artists")
    public String list(Model model) {
        model.addAttribute("artists", artistService.findAll());
        return "artists";
    }

    @PostMapping("/artists")
    public String create(@ModelAttribute Artist artist) {
        artistService.create(artist);
        return "redirect:/artists";
    }

    @PostMapping("/artists/{id}")
    public String update(@PathVariable Integer id,
                         @ModelAttribute Artist artist) {
        artist.setId(id);
        artistService.update(artist);
        return "redirect:/artists";
    }

    @PostMapping("/artists/{id}/delete")
    public String delete(@PathVariable Integer id) {
        artistService.delete(id);
        return "redirect:/artists";
    }
}
