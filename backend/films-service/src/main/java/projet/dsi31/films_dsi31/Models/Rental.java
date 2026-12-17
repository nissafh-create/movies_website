package projet.dsi31.films_dsi31.Models;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@Entity
public class Rental {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long rentalID;

    @Column(nullable = false)
    private String username;

    @ManyToOne
    @JoinColumn(name = "filmID")
    private Film film;

    private LocalDateTime startDate;
    private LocalDateTime endDate;
    private Double totalPrice;
    private String status; // EN_COURS or TERMINEE
}
