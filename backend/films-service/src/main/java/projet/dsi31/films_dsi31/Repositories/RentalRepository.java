package projet.dsi31.films_dsi31.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import projet.dsi31.films_dsi31.Models.Rental;

import java.util.List;

public interface RentalRepository extends JpaRepository<Rental, Long> {
    List<Rental> findByUsernameOrderByStartDateDesc(String username);
    boolean existsByUsernameAndFilmFilmIDAndStatus(String username, Long filmID, String status);
}
