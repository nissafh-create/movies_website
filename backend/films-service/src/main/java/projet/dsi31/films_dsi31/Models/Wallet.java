package projet.dsi31.films_dsi31.Models;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@Entity
public class Wallet {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long walletID;

    @Column(unique = true, nullable = false)
    private String username;

    private Double balance = 0.0;

    public Wallet(String username, Double balance) {
        this.username = username;
        this.balance = balance;
    }
}
