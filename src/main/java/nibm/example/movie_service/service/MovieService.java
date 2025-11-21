package nibm.example.movie_service.service;

import nibm.example.movie_service.data.Movie;
import nibm.example.movie_service.data.MovieRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class MovieService {

    @Autowired
    private MovieRepository movieRepo;

    public List<Movie> getAllMovies() {
        return movieRepo.findAll();
    }

    public Movie getMovieById(int movieId) {
        Optional<Movie> movie = movieRepo.findById(movieId);
        if (movie.isPresent()) {
            return movie.get();
        }
        return null;
    }

    public Movie createMovie(Movie movie) {
        return movieRepo.save(movie);
    }

    public Movie updateMovie(Movie movie) {
        return movieRepo.save(movie);
    }

    public void deleteMovieById(int movieId) {
        movieRepo.deleteById(movieId);
    }

    public List<Movie> getMoviesByGenre(String genre) {
        return movieRepo.getMoviesByGenre(genre);
    }

    public List<Movie> getMoviesByStatus(String status) {
        return movieRepo.getMoviesByStatus(status);
    }

    public List<Movie> searchMoviesByTitle(String title) {
        return movieRepo.searchMoviesByTitle(title);
    }

    public List<Movie> getMoviesByRating(double rating) {
        return movieRepo.getMoviesByRating(rating);
    }

    public List<Movie> getMoviesByLanguage(String language) {
        return movieRepo.getMoviesByLanguage(language);
    }
}