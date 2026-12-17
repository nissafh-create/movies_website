import { CommonModule } from '@angular/common';
import { ChangeDetectorRef, Component, inject, OnInit } from '@angular/core';
import { RouterLink } from '@angular/router';
import { Film } from '../models/film.model';
import { FilmService } from '../services/film';

@Component({
  imports: [CommonModule, RouterLink],
  selector: 'app-favorites',
  styles: ``,
  templateUrl: './favorites.html',
})
export class Favorites implements OnInit {
  favorites: Film[] = [];

  private filmService = inject(FilmService);
  private cdr = inject(ChangeDetectorRef);

  ngOnInit(): void {
    this.loadFavorites();
  }

  loadFavorites(): void {
    this.filmService.getMyFavorites().subscribe((films) => {
      this.favorites = films;
      this.cdr.markForCheck();
    });
  }

  removeFavorite(filmID: number): void {
    this.filmService.toggleFavorite(filmID).subscribe(() => {
      this.loadFavorites();
    });
  }
}
