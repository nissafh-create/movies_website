package projet.dsi31.films_dsi31.RestControllers;

import lombok.AllArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import projet.dsi31.films_dsi31.Models.Rental;
import projet.dsi31.films_dsi31.Services.RentalService;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/rentals")
@CrossOrigin
@AllArgsConstructor
public class RentalRestController {

    private final RentalService rentalService;

    @PostMapping
    public Rental rentFilm(Authentication auth, @RequestBody Map<String, Object> body) {
        Long filmId = Long.valueOf(body.get("filmID").toString());
        int days = Integer.parseInt(body.get("days").toString());
        return rentalService.rentFilm(auth.getName(), filmId, days);
    }

    @GetMapping("/my")
    public List<Rental> getMyRentals(Authentication auth) {
        return rentalService.getMyRentals(auth.getName());
    }

    @GetMapping("/{id}/watch-link")
    public Map<String, Object> getWatchLink(Authentication auth, @PathVariable("id") Long id) {
        boolean isAdmin = auth.getAuthorities().stream()
                .anyMatch(a -> "ADMIN".equals(a.getAuthority()));
        return rentalService.getWatchLink(auth.getName(), isAdmin, id);
    }
}
