package projet.dsi31.films_dsi31.RestControllers;

import lombok.AllArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import projet.dsi31.films_dsi31.Models.Wallet;
import projet.dsi31.films_dsi31.Models.WalletTransaction;
import projet.dsi31.films_dsi31.Services.WalletService;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/wallet")
@CrossOrigin
@AllArgsConstructor
public class WalletRestController {

    private final WalletService walletService;

    @GetMapping
    public Wallet getMyWallet(Authentication auth) {
        return walletService.getOrCreateWallet(auth.getName());
    }

    @PostMapping("/topup")
    public Wallet topUp(Authentication auth, @RequestBody Map<String, Double> body) {
        Double amount = body.get("amount");
        return walletService.topUp(auth.getName(), amount);
    }

    @GetMapping("/transactions")
    public List<WalletTransaction> getTransactions(Authentication auth) {
        return walletService.getTransactions(auth.getName());
    }
}
