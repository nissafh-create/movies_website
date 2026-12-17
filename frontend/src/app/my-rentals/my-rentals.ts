import { CommonModule } from '@angular/common';
import { ChangeDetectorRef, Component, inject, OnInit } from '@angular/core';
import { RouterLink } from '@angular/router';
import { Rental, WatchLinkResponse } from '../models/rental.model';
import { FilmService } from '../services/film';

@Component({
  imports: [CommonModule, RouterLink],
  selector: 'app-my-rentals',
  styles: ``,
  templateUrl: './my-rentals.html',
})
export class MyRentals implements OnInit {
  rentals: Rental[] = [];
  activeWatchLink?: WatchLinkResponse;
  videoLoadError: boolean = false;
  errorMessage: string = '';

  private filmService = inject(FilmService);
  private cdr = inject(ChangeDetectorRef);

  ngOnInit(): void {
    this.loadRentals();
  }

  loadRentals(): void {
    this.filmService.getMyRentals().subscribe({
      next: (data) => {
        this.rentals = data;
        this.cdr.markForCheck();
      },
      error: () => {
        this.errorMessage = 'Failed to load rentals.';
        this.cdr.markForCheck();
      },
    });
  }

  watchFilm(rental: Rental): void {
    this.videoLoadError = false;
    this.errorMessage = '';
    this.filmService.getWatchLink(rental.rentalID).subscribe({
      next: (link) => {
        this.activeWatchLink = link;
        this.cdr.markForCheck();
      },
      error: (err) => {
        this.errorMessage = err?.error?.message || 'Could not generate watch link.';
        this.cdr.markForCheck();
      },
    });
  }

  onVideoError(): void {
    this.videoLoadError = true;
    this.cdr.markForCheck();
  }

  closePlayer(): void {
    this.activeWatchLink = undefined;
    this.videoLoadError = false;
  }
}
