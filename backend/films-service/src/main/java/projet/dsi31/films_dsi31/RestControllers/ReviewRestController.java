package projet.dsi31.films_dsi31.RestControllers;

import lombok.AllArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import projet.dsi31.films_dsi31.Models.Review;
import projet.dsi31.films_dsi31.Services.ReviewService;

import java.util.Map;

@RestController
@RequestMapping("/api/reviews")
@CrossOrigin
@AllArgsConstructor
public class ReviewRestController {

    private final ReviewService reviewService;

    @GetMapping("/film/{filmId}")
    public Map<String, Object> getFilmReviews(@PathVariable("filmId") Long filmId) {
        return reviewService.getFilmReviews(filmId);
    }

    @PostMapping("/film/{filmId}")
    public Review addOrUpdateReview(
            Authentication auth,
            @PathVariable("filmId") Long filmId,
            @RequestBody Map<String, Object> body) {
        Integer rating = Integer.valueOf(body.get("rating").toString());
        String comment = body.get("comment") != null ? body.get("comment").toString() : "";
        return reviewService.addOrUpdateReview(auth.getName(), filmId, rating, comment);
    }

    @DeleteMapping("/{id}")
    public void deleteReview(Authentication auth, @PathVariable("id") Long id) {
        boolean isAdmin = auth.getAuthorities().stream()
                .anyMatch(a -> "ADMIN".equals(a.getAuthority()));
        reviewService.deleteReview(auth.getName(), isAdmin, id);
    }
}
