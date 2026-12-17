import { CommonModule } from '@angular/common';
import { ChangeDetectorRef, Component, inject, OnInit } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { Wallet, WalletTransaction } from '../models/wallet.model';
import { FilmService } from '../services/film';

@Component({
  imports: [CommonModule, FormsModule],
  selector: 'app-wallet',
  styles: ``,
  templateUrl: './wallet.html',
})
export class WalletComponent implements OnInit {
  wallet?: Wallet;
  transactions: WalletTransaction[] = [];
  customAmount: number = 20;
  message: string = '';
  errorMessage: string = '';

  private filmService = inject(FilmService);
  private cdr = inject(ChangeDetectorRef);

  ngOnInit(): void {
    this.loadWalletData();
  }

  loadWalletData(): void {
    this.filmService.getWallet().subscribe((w) => {
      this.wallet = w;
      this.cdr.markForCheck();
    });
    this.filmService.getWalletTransactions().subscribe((txs) => {
      this.transactions = txs;
      this.cdr.markForCheck();
    });
  }

  topUp(amount: number): void {
    this.message = '';
    this.errorMessage = '';
    this.filmService.topUpWallet(amount).subscribe({
      next: () => {
        this.message = `Added ${amount} € to your wallet.`;
        this.loadWalletData();
      },
      error: (err) => {
        this.errorMessage = err?.error?.message || 'Top-up failed (must be between 1 and 500 €).';
        this.cdr.markForCheck();
      },
    });
  }
}
