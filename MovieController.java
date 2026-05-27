package com.example.demo.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/v1/movies")
public class MovieController {

    private final List<Movie> movies = new ArrayList<>();

    public MovieController() {
        movies.add(new Movie("M001", "Inception", "Sci-Fi", 8.8));
        movies.add(new Movie("M002", "Parasite", "Drama", 8.6));
        movies.add(new Movie("M003", "Interstellar", "Sci-Fi", 8.7));
        movies.add(new Movie("M004", "The Dark Knight", "Action", 9.0));
        movies.add(new Movie("M005", "Your Name", "Animation", 8.4));
    }

    /*
     * Endpoint 1:
     * Lấy danh sách tất cả phim hoặc lọc phim theo thể loại.
     *
     * Ví dụ:
     * GET /api/v1/movies
     * GET /api/v1/movies?genre=Sci-Fi
     */
    @GetMapping
    public ResponseEntity<List<Movie>> getMovies(
            @RequestParam(required = false) String genre
    ) {
        if (genre == null || genre.isBlank()) {
            return ResponseEntity.ok(movies);
        }

        List<Movie> filteredMovies = movies.stream()
                .filter(movie -> movie.getGenre().equalsIgnoreCase(genre))
                .toList();

        return ResponseEntity.ok(filteredMovies);
    }

    /*
     * Endpoint 2:
     * Lấy chi tiết một phim theo movieId.
     *
     * Ví dụ:
     * GET /api/v1/movies/M001
     */
    @GetMapping("/{movieId}")
    public ResponseEntity<?> getMovieById(
            @PathVariable String movieId
    ) {
        Movie foundMovie = movies.stream()
                .filter(movie -> movie.getMovieId().equalsIgnoreCase(movieId))
                .findFirst()
                .orElse(null);

        if (foundMovie == null) {
            return ResponseEntity
                    .status(404)
                    .body(new ErrorResponse("Không tìm thấy phim có movieId = " + movieId));
        }

        return ResponseEntity.ok(foundMovie);
    }

    public static class Movie {
        private String movieId;
        private String title;
        private String genre;
        private double rating;

        public Movie() {
        }

        public Movie(String movieId, String title, String genre, double rating) {
            this.movieId = movieId;
            this.title = title;
            this.genre = genre;
            this.rating = rating;
        }

        public String getMovieId() {
            return movieId;
        }

        public void setMovieId(String movieId) {
            this.movieId = movieId;
        }

        public String getTitle() {
            return title;
        }

        public void setTitle(String title) {
            this.title = title;
        }

        public String getGenre() {
            return genre;
        }

        public void setGenre(String genre) {
            this.genre = genre;
        }

        public double getRating() {
            return rating;
        }

        public void setRating(double rating) {
            this.rating = rating;
        }
    }

    public static class ErrorResponse {
        private String message;

        public ErrorResponse() {
        }

        public ErrorResponse(String message) {
            this.message = message;
        }

        public String getMessage() {
            return message;
        }

        public void setMessage(String message) {
            this.message = message;
        }
    }
}