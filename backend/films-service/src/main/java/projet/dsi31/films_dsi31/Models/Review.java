package projet.dsi31.films_dsi31.Models;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@Entity
public class Review {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long reviewID;

    @Column(nullable = false)
    private String username;

    @ManyToOne
    @JoinColumn(name = "filmID")
    private Film film;

    private Integer rating; // 1 to 5
    private String comment;
    private LocalDateTime createdAt = LocalDateTime.now();
}
