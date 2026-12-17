import { CommonModule } from '@angular/common';
import { ChangeDetectorRef, Component, inject, OnInit } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { Film } from '../models/film.model';
import { Genre } from '../models/genre.model';
import { FilmService } from '../services/film';
import { AuthService } from '../services/auth.service';
import { RouterLink } from '@angular/router';

@Component({
  imports: [CommonModule, FormsModule, RouterLink],
  selector: 'app-films',
  styles: ``,
  templateUrl: './films.html',
})
export class Films implements OnInit {

  films: Film[] = [];
  genres: Genre[] = [];

  searchTitle: string = '';
  selectedGenreId: number | null = null;
  sortBy: string = 'filmID';
  sortDir: string = 'asc';
  currentPage: number = 0;
  pageSize: number = 6;
  totalPages: number = 0;
  totalElements: number = 0;

  private filmService = inject(FilmService);
  public authService = inject(AuthService);
  private cdr = inject(ChangeDetectorRef);

  ngOnInit(): void {
    this.filmService.listGenres().subscribe({
      next: (res) => {
        this.genres = res._embedded.genres;
        this.cdr.markForCheck();
      },
    });
    this.loadFilms();
  }

  loadFilms(): void {
    this.filmService
      .searchFilmsPaged(
        this.searchTitle,
        this.selectedGenreId,
        this.currentPage,
        this.pageSize,
        this.sortBy,
        this.sortDir
      )
      .subscribe({
        next: (page) => {
          this.films = page.content;
          this.totalPages = page.totalPages;
          this.totalElements = page.totalElements;
          this.currentPage = page.number;
          this.cdr.markForCheck();
        },
        error: (err) => {
          console.error('Failed to load films:', err);
        },
      });
  }

  onFilterChange(): void {
    this.currentPage = 0;
    this.loadFilms();
  }

  goToPage(page: number): void {
    if (page >= 0 && page < this.totalPages) {
      this.currentPage = page;
      this.loadFilms();
    }
  }

  deleteFilm(f: Film) {
    let conf = confirm(`Are you sure you want to delete ${f.filmTitle} ?`);
    if (conf) {
      this.filmService.deleteFilm(f.filmID).subscribe(() => {
        this.loadFilms();
      });
    }
  }

}
