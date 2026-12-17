package projet.dsi31.films_dsi31.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import projet.dsi31.films_dsi31.Models.Favorite;

import java.util.List;
import java.util.Optional;

public interface FavoriteRepository extends JpaRepository<Favorite, Long> {
    List<Favorite> findByUsernameOrderByCreatedAtDesc(String username);
    Optional<Favorite> findByUsernameAndFilmFilmID(String username, Long filmID);
    boolean existsByUsernameAndFilmFilmID(String username, Long filmID);
}
