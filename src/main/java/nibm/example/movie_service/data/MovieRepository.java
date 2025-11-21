package nibm.example.movie_service.data;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MovieRepository extends JpaRepository<Movie, Integer> {

    @Query("SELECT m FROM Movie m WHERE m.genre = ?1")
    public List<Movie> getMoviesByGenre(String genre);

    @Query("SELECT m FROM Movie m WHERE m.status = ?1")
    public List<Movie> getMoviesByStatus(String status);

    @Query("SELECT m FROM Movie m WHERE m.title LIKE %?1%")
    public List<Movie> searchMoviesByTitle(String title);

    @Query("SELECT m FROM Movie m WHERE m.rating = ?1")
    public List<Movie> getMoviesByRating(double rating);

    @Query("SELECT m FROM Movie m WHERE m.language = ?1")
    public List<Movie> getMoviesByLanguage(String language);
}
