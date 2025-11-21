package nibm.example.movie_service.controller;

import nibm.example.movie_service.data.Movie;
import nibm.example.movie_service.service.MovieService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class MovieController {

    @Autowired
    private MovieService movieService;

    @GetMapping(path = "/movies")
    public List<Movie> getAllMovies() {
        return movieService.getAllMovies();
    }

    @GetMapping(path = "/movies/{movie_id}")
    public Movie getMovieById(@PathVariable("movie_id") int movieId) { // Fixed parameter name
        return movieService.getMovieById(movieId);
    }

    @PostMapping(path = "/movies")
    public Movie createMovie(@RequestBody Movie movie) {
        return movieService.createMovie(movie);
    }

    @PutMapping(path = "/movies")
    public Movie updateMovie(@RequestBody Movie movie) {
        return movieService.updateMovie(movie);
    }

    @DeleteMapping(path = "/movies/{movie_id}")
    public void deleteMovieById(@PathVariable("movie_id") int movieId) { // Fixed parameter name
        movieService.deleteMovieById(movieId);
    }

    // Get movies by genre
    @GetMapping(path = "/movies/genre/{genre}")
    public List<Movie> getMoviesByGenre(@PathVariable String genre) {
        return movieService.getMoviesByGenre(genre);
    }

    // Get movies by status (NOW_SHOWING, COMING_SOON)
    @GetMapping("/movies/status/{status}")
    public List<Movie> getMoviesByStatus(@PathVariable String status) {
        return movieService.getMoviesByStatus(status);
    }

    // Search movies by title
    @GetMapping("/movies/search/title")
    public List<Movie> searchMoviesByTitle(@RequestParam String title) {
        return movieService.searchMoviesByTitle(title);
    }

    // Get movies by rating
    @GetMapping("/movies/rating/{rating}")
    public List<Movie> getMoviesByRating(@PathVariable double rating) { // Changed to double for rating
        return movieService.getMoviesByRating(rating);
    }

    // Get movies by language
    @GetMapping("/movies/language/{language}")
    public List<Movie> getMoviesByLanguage(@PathVariable String language) {
        return movieService.getMoviesByLanguage(language);
    }
}