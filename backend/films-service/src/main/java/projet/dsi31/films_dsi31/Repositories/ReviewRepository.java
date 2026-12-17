package projet.dsi31.films_dsi31.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import projet.dsi31.films_dsi31.Models.Review;

import java.util.List;
import java.util.Optional;

public interface ReviewRepository extends JpaRepository<Review, Long> {
    List<Review> findByFilmFilmIDOrderByCreatedAtDesc(Long filmID);
    Optional<Review> findByUsernameAndFilmFilmID(String username, Long filmID);
}
