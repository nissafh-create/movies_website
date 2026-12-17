package projet.dsi31.films_dsi31.Services;

import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import projet.dsi31.films_dsi31.Models.Favorite;
import projet.dsi31.films_dsi31.Models.Film;
import projet.dsi31.films_dsi31.Repositories.FavoriteRepository;
import projet.dsi31.films_dsi31.Repositories.FilmRepository;

import java.util.List;
import java.util.Optional;

@Service
@AllArgsConstructor
public class FavoriteService {

    private final FavoriteRepository favoriteRepository;
    private final FilmRepository filmRepository;

    public List<Film> getMyFavorites(String username) {
        return favoriteRepository.findByUsernameOrderByCreatedAtDesc(username)
                .stream()
                .map(Favorite::getFilm)
                .toList();
    }

    public boolean toggleFavorite(String username, Long filmId) {
        Optional<Favorite> existing = favoriteRepository.findByUsernameAndFilmFilmID(username, filmId);
        if (existing.isPresent()) {
            favoriteRepository.delete(existing.get());
            return false;
        }
        Film film = filmRepository.findById(filmId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Film not found"));
        Favorite fav = new Favorite();
        fav.setUsername(username);
        fav.setFilm(film);
        favoriteRepository.save(fav);
        return true;
    }

    public boolean isFavorite(String username, Long filmId) {
        return favoriteRepository.existsByUsernameAndFilmFilmID(username, filmId);
    }
}
