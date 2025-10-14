package com.example.bestoftheyear.controller;

import com.example.bestoftheyear.model.Movie;
import com.example.bestoftheyear.model.Song;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@Controller
public class MainController {

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("name", "by ...");
        return "index";
    }

    @GetMapping("/movies")
    public String movies(Model model) {
        model.addAttribute("movies", getBestMovies());
        return "movies";
    }

    @GetMapping("/movies/{id}")
    public String movieDetail(@PathVariable int id, Model model) {
        Movie movie = getBestMovies().stream()
                .filter(m -> m.getId() == id)
                .findFirst()
                .orElse(null);
        model.addAttribute("movie", movie);
        return "movie-detail";
    }

    @GetMapping("/songs")
    public String songs(Model model) {
        model.addAttribute("songs", getBestSongs());
        return "songs";
    }

    @GetMapping("/songs/{id}")
    public String songDetail(@PathVariable int id, Model model) {
        Song song = getBestSongs().stream()
                .filter(s -> s.getId() == id)
                .findFirst()
                .orElse(null);
        model.addAttribute("song", song);
        return "song-detail";
    }

    private List<Movie> getBestMovies() {
        return Arrays.asList(
                new Movie(1, "Primo"),
                new Movie(2, "Secondo"),
                new Movie(3, "Terzo"),
                new Movie(4, "Quarto"),
                new Movie(5, "Quinto")
        );
    }

    private List<Song> getBestSongs() {
        return Arrays.asList(
                new Song(1, "Canzone Uno"),
                new Song(2, "Canzone Due"),
                new Song(3, "Canzone Tre"),
                new Song(4, "Canzone Quattro"),
                new Song(5, "Canzone Cinque")
        );
    }
}
