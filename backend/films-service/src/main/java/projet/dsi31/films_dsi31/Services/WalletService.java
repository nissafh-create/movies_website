package projet.dsi31.films_dsi31.Services;

import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import projet.dsi31.films_dsi31.Models.Wallet;
import projet.dsi31.films_dsi31.Models.WalletTransaction;
import projet.dsi31.films_dsi31.Repositories.WalletRepository;
import projet.dsi31.films_dsi31.Repositories.WalletTransactionRepository;

import java.util.List;

@Service
@AllArgsConstructor
public class WalletService {

    private final WalletRepository walletRepository;
    private final WalletTransactionRepository transactionRepository;

    public Wallet getOrCreateWallet(String username) {
        return walletRepository.findByUsername(username)
                .orElseGet(() -> walletRepository.save(new Wallet(username, 0.0)));
    }

    public Wallet topUp(String username, Double amount) {
        if (amount == null || amount <= 0 || amount > 500) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Amount must be between 1 and 500");
        }
        Wallet wallet = getOrCreateWallet(username);
        wallet.setBalance(Math.round((wallet.getBalance() + amount) * 100.0) / 100.0);
        walletRepository.save(wallet);
        transactionRepository.save(new WalletTransaction(username, amount, "RECHARGE", "Wallet top-up"));
        return wallet;
    }

    public void deduct(String username, Double amount, String description) {
        Wallet wallet = getOrCreateWallet(username);
        if (wallet.getBalance() < amount) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Insufficient wallet balance");
        }
        wallet.setBalance(Math.round((wallet.getBalance() - amount) * 100.0) / 100.0);
        walletRepository.save(wallet);
        transactionRepository.save(new WalletTransaction(username, -amount, "LOCATION", description));
    }

    public List<WalletTransaction> getTransactions(String username) {
        return transactionRepository.findByUsernameOrderByCreatedAtDesc(username);
    }
}
