import { CommonModule } from '@angular/common';
import { ChangeDetectorRef, Component, inject, OnInit } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { ActivatedRoute, RouterLink } from '@angular/router';
import { Film } from '../models/film.model';
import { Review } from '../models/review.model';
import { AuthService } from '../services/auth.service';
import { FilmService } from '../services/film';

@Component({
  imports: [CommonModule, FormsModule, RouterLink],
  selector: 'app-film-details',
  styles: ``,
  templateUrl: './film-details.html',
})
export class FilmDetails implements OnInit {
  film?: Film;
  days: number = 3;
  walletBalance: number = 0;
  isFavorite: boolean = false;

  reviews: Review[] = [];
  averageRating: number = 0;
  reviewsCount: number = 0;
  newRating: number = 5;
  newComment: string = '';

  message: string = '';
  errorMessage: string = '';

  private route = inject(ActivatedRoute);
  private filmService = inject(FilmService);
  public authService = inject(AuthService);
  private cdr = inject(ChangeDetectorRef);

  ngOnInit(): void {
    const id = +this.route.snapshot.params['id'];
    this.loadFilm(id);
    this.loadReviews(id);
    this.loadWallet();
    this.loadFavoriteStatus(id);
  }

  loadFilm(id: number): void {
    this.filmService.getFilmById(id).subscribe({
      next: (film) => {
        this.film = film;
        this.cdr.markForCheck();
      },
      error: () => {
        this.errorMessage = 'Failed to load film details.';
        this.cdr.markForCheck();
      },
    });
  }

  loadWallet(): void {
    this.filmService.getWallet().subscribe({
      next: (w) => {
        this.walletBalance = w.balance;
        this.cdr.markForCheck();
      },
    });
  }

  loadFavoriteStatus(id: number): void {
    this.filmService.checkFavorite(id).subscribe({
      next: (res) => {
        this.isFavorite = res.favorite;
        this.cdr.markForCheck();
      },
    });
  }

  loadReviews(id: number): void {
    this.filmService.getFilmReviews(id).subscribe({
      next: (res) => {
        this.reviews = res.reviews;
        this.averageRating = res.averageRating;
        this.reviewsCount = res.count;
        this.cdr.markForCheck();
      },
    });
  }

  getTotalPrice(): number {
    const pricePerDay = this.film?.rentalPricePerDay ?? 2.99;
    return Math.round(pricePerDay * this.days * 100) / 100;
  }

  rentFilm(): void {
    if (!this.film) return;
    this.message = '';
    this.errorMessage = '';
    this.filmService.rentFilm(this.film.filmID, this.days).subscribe({
      next: () => {
        this.message = 'Film rented successfully! Go to My Rentals to watch it.';
        this.loadWallet();
        this.cdr.markForCheck();
      },
      error: (err) => {
        this.errorMessage = err?.error?.message || 'Could not rent this film (check your wallet balance or active rentals).';
        this.cdr.markForCheck();
      },
    });
  }

  toggleFavorite(): void {
    if (!this.film) return;
    this.filmService.toggleFavorite(this.film.filmID).subscribe({
      next: (res) => {
        this.isFavorite = res.favorite;
        this.cdr.markForCheck();
      },
    });
  }

  submitReview(): void {
    if (!this.film) return;
    this.filmService.addReview(this.film.filmID, this.newRating, this.newComment).subscribe({
      next: () => {
        this.newComment = '';
        this.loadReviews(this.film!.filmID);
      },
    });
  }

  deleteReview(reviewID: number): void {
    if (!this.film) return;
    this.filmService.deleteReview(reviewID).subscribe({
      next: () => {
        this.loadReviews(this.film!.filmID);
      },
    });
  }
}
