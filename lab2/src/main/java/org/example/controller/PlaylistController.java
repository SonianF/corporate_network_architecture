package org.example.controller;

import org.example.model.Playlist;
import org.example.service.UserService;
import org.example.model.Track;
import org.example.service.PlaylistService;
import org.example.service.TrackService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class PlaylistController {

    private final PlaylistService playlistService;
    private final TrackService trackService;
    private final UserService userService;

    public PlaylistController(PlaylistService playlistService,
                              TrackService trackService,
                              UserService userService) {
        this.playlistService = playlistService;
        this.trackService = trackService;
        this.userService = userService;
    }

    @GetMapping("/playlists")
    public String list(Model model) {
        model.addAttribute("playlists", playlistService.findAll());
        model.addAttribute("users", userService.findAll());
        return "playlists";
    }

    @GetMapping("/playlists/{id}/tracks")
    public String listTracks(@PathVariable Integer id, Model model) {

        Playlist playlist = playlistService.findById(id);

        if (playlist == null) {
            return "redirect:/playlists";
        }

        model.addAttribute("playlist", playlist);
        model.addAttribute("availableTracks", trackService.findAll());

        return "playlist-tracks";
    }

    @PostMapping("/playlists")
    public String create(@ModelAttribute Playlist playlist,
                         @RequestParam Integer userId) {
        playlistService.create(playlist, userId);
        return "redirect:/playlists";
    }

    @PostMapping("/playlists/{id}")
    public String update(@PathVariable Integer id,
                         @ModelAttribute Playlist playlist) {
        playlist.setId(id);
        playlistService.update(playlist);
        return "redirect:/playlists";
    }

    @PostMapping("/playlists/{id}/tracks")
    public String addTrack(@PathVariable Integer id,
                           @RequestParam Integer trackId) {

        playlistService.addTrack(id, trackId);

        return "redirect:/playlists/" + id + "/tracks";
    }

    @PostMapping("/playlists/{id}/tracks/{trackId}/delete")
    public String deleteTrack(@PathVariable Integer id,
                              @PathVariable Integer trackId) {
        playlistService.removeTrack(id, trackId);
        return "redirect:/playlists/" + id + "/tracks";
    }

    @PostMapping("/playlists/{id}/delete")
    public String deletePlaylist(@PathVariable Integer id) {
        playlistService.delete(id);
        return "redirect:/playlists";
    }

    @PostMapping("/playlists/{id}/tracks/{oldTrackId}")
    public String replaceTrack(@PathVariable Integer id,
                               @PathVariable Integer oldTrackId,
                               @RequestParam Integer trackId) {
        playlistService.replaceTrack(id, oldTrackId, trackId);
        return "redirect:/playlists/" + id + "/tracks";
    }

}