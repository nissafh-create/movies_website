package projet.dsi31.films_dsi31.Services;

import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import projet.dsi31.films_dsi31.Models.Film;
import projet.dsi31.films_dsi31.Models.Rental;
import projet.dsi31.films_dsi31.Repositories.FilmRepository;
import projet.dsi31.films_dsi31.Repositories.RentalRepository;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
@AllArgsConstructor
public class RentalService {

    private final RentalRepository rentalRepository;
    private final FilmRepository filmRepository;
    private final WalletService walletService;
    private final R2StorageService r2StorageService;

    public Rental rentFilm(String username, Long filmId, int days) {
        if (days < 1 || days > 90) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Rental duration must be between 1 and 90 days");
        }
        if (rentalRepository.existsByUsernameAndFilmFilmIDAndStatus(username, filmId, "EN_COURS")) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "You already have an active rental for this film");
        }

        Film film = filmRepository.findById(filmId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Film not found"));

        double pricePerDay = film.getRentalPricePerDay() != null ? film.getRentalPricePerDay() : 2.99;
        double totalPrice = Math.round(pricePerDay * days * 100.0) / 100.0;

        walletService.deduct(username, totalPrice, "Rental: " + film.getFilmTitle() + " (" + days + " days)");

        LocalDateTime now = LocalDateTime.now();
        Rental rental = new Rental();
        rental.setUsername(username);
        rental.setFilm(film);
        rental.setStartDate(now);
        rental.setEndDate(now.plusDays(days));
        rental.setTotalPrice(totalPrice);
        rental.setStatus("EN_COURS");

        return rentalRepository.save(rental);
    }

    public List<Rental> getMyRentals(String username) {
        List<Rental> rentals = rentalRepository.findByUsernameOrderByStartDateDesc(username);
        LocalDateTime now = LocalDateTime.now();
        for (Rental r : rentals) {
            if ("EN_COURS".equals(r.getStatus()) && r.getEndDate().isBefore(now)) {
                r.setStatus("TERMINEE");
                rentalRepository.save(r);
            }
        }
        return rentals;
    }

    public Map<String, Object> getWatchLink(String username, boolean isAdmin, Long rentalId) {
        Rental rental = rentalRepository.findById(rentalId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Rental not found"));

        if (!rental.getUsername().equals(username) && !isAdmin) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Not allowed to watch this rental");
        }

        LocalDateTime now = LocalDateTime.now();
        if (rental.getEndDate().isBefore(now) || "TERMINEE".equals(rental.getStatus())) {
            rental.setStatus("TERMINEE");
            rentalRepository.save(rental);
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Rental has expired");
        }

        Duration remaining = Duration.between(now, rental.getEndDate());
        Duration validFor = remaining.compareTo(Duration.ofHours(4)) < 0 ? remaining : Duration.ofHours(4);

        String videoKey = rental.getFilm().getVideoKey();
        if (videoKey == null || videoKey.isBlank()) {
            videoKey = "demo_" + rental.getFilm().getFilmID() + ".mp4";
        }

        String watchUrl = r2StorageService.generatePresignedWatchUrl(videoKey, validFor);

        Map<String, Object> result = new HashMap<>();
        result.put("watchUrl", watchUrl);
        result.put("expiresAt", now.plus(validFor));
        result.put("filmTitle", rental.getFilm().getFilmTitle());
        result.put("rentalId", rental.getRentalID());
        return result;
    }
}
