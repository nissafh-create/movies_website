package projet.dsi31.films_dsi31.Models;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@Entity
public class Favorite {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long favoriteID;

    @Column(nullable = false)
    private String username;

    @ManyToOne
    @JoinColumn(name = "filmID")
    private Film film;

    private LocalDateTime createdAt = LocalDateTime.now();
}
