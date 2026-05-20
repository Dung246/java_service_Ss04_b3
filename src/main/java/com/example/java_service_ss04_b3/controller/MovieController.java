package com.example.java_service_ss04_b3.controller;

import com.example.java_service_ss04_b3.model.Movie;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/v1/movies")
public class MovieController {
    @GetMapping("/{movieId}")
    public Movie getMovieById(@PathVariable String movieId) {

        return new Movie(
                movieId,
                "Interstellar",
                "Sci-Fi"
        );
    }
    @GetMapping
    public List<Movie> getMoviesByGenre(
            @RequestParam String genre) {
        List<Movie> movies = new ArrayList<>();
        movies.add(new Movie("M001", "Interstellar", genre));
        movies.add(new Movie("M002", "Inception", genre));
        return movies;
    }
}