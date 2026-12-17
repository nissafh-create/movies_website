package projet.dsi31.films_dsi31.Models;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@Entity
public class WalletTransaction {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long transactionID;

    @Column(nullable = false)
    private String username;

    private Double amount;
    private String type; // RECHARGE or LOCATION
    private String description;
    private LocalDateTime createdAt = LocalDateTime.now();

    public WalletTransaction(String username, Double amount, String type, String description) {
        this.username = username;
        this.amount = amount;
        this.type = type;
        this.description = description;
        this.createdAt = LocalDateTime.now();
    }
}
