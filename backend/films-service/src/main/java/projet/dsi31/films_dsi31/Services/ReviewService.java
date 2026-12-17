package projet.dsi31.films_dsi31.Services;

import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import projet.dsi31.films_dsi31.Models.Film;
import projet.dsi31.films_dsi31.Models.Review;
import projet.dsi31.films_dsi31.Repositories.FilmRepository;
import projet.dsi31.films_dsi31.Repositories.ReviewRepository;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
@AllArgsConstructor
public class ReviewService {

    private final ReviewRepository reviewRepository;
    private final FilmRepository filmRepository;

    public Map<String, Object> getFilmReviews(Long filmId) {
        List<Review> reviews = reviewRepository.findByFilmFilmIDOrderByCreatedAtDesc(filmId);
        double avg = reviews.stream()
                .mapToInt(Review::getRating)
                .average()
                .orElse(0.0);
        avg = Math.round(avg * 10.0) / 10.0;

        Map<String, Object> result = new HashMap<>();
        result.put("reviews", reviews);
        result.put("averageRating", avg);
        result.put("count", reviews.size());
        return result;
    }

    public Review addOrUpdateReview(String username, Long filmId, Integer rating, String comment) {
        if (rating == null || rating < 1 || rating > 5) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Rating must be between 1 and 5");
        }
        Film film = filmRepository.findById(filmId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Film not found"));

        Review review = reviewRepository.findByUsernameAndFilmFilmID(username, filmId)
                .orElse(new Review());
        review.setUsername(username);
        review.setFilm(film);
        review.setRating(rating);
        review.setComment(comment);
        review.setCreatedAt(LocalDateTime.now());
        return reviewRepository.save(review);
    }

    public void deleteReview(String username, boolean isAdmin, Long reviewId) {
        Review review = reviewRepository.findById(reviewId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Review not found"));
        if (!review.getUsername().equals(username) && !isAdmin) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Not allowed to delete this review");
        }
        reviewRepository.delete(review);
    }
}
