package projet.dsi31.films_dsi31.RestControllers;

import lombok.AllArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import projet.dsi31.films_dsi31.Models.Film;
import projet.dsi31.films_dsi31.Services.FavoriteService;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/favorites")
@CrossOrigin
@AllArgsConstructor
public class FavoriteRestController {

    private final FavoriteService favoriteService;

    @GetMapping
    public List<Film> getMyFavorites(Authentication auth) {
        return favoriteService.getMyFavorites(auth.getName());
    }

    @PostMapping("/toggle/{filmId}")
    public Map<String, Boolean> toggleFavorite(Authentication auth, @PathVariable("filmId") Long filmId) {
        boolean isFav = favoriteService.toggleFavorite(auth.getName(), filmId);
        return Map.of("favorite", isFav);
    }

    @GetMapping("/check/{filmId}")
    public Map<String, Boolean> checkFavorite(Authentication auth, @PathVariable("filmId") Long filmId) {
        boolean isFav = favoriteService.isFavorite(auth.getName(), filmId);
        return Map.of("favorite", isFav);
    }
}
