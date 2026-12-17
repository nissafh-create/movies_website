import { inject, Service } from '@angular/core';
import { Film } from '../models/film.model';
import { Genre } from '../models/genre.model';
import { GenreWrapper } from '../models/genre-wrapper.model';
import { Observable } from 'rxjs';
import { HttpClient, HttpHeaders, HttpParams } from '@angular/common/http';
import { FilmPage } from '../models/page.model';
import { Rental, WatchLinkResponse } from '../models/rental.model';
import { Wallet, WalletTransaction } from '../models/wallet.model';
import { Review, ReviewResponse } from '../models/review.model';

const httpOptions = {
    headers: new HttpHeaders({ 'Content-Type': 'application/json' })
};

@Service()
export class FilmService {

    apiURL: string = 'http://localhost:8080/films/api';
    apiURLGenre: string = 'http://localhost:8080/films/genre';
    private http = inject(HttpClient);

    getFilms(): Observable<Film[]> {
        return this.http.get<Film[]>(this.apiURL + "/all");
    }

    addFilm(film: Film): Observable<Film> {
        return this.http.post<Film>(this.apiURL + "/addfilm", film, httpOptions);
    }

    deleteFilm(id: number): Observable<void> {
        const url = `${this.apiURL}/delfilm/${id}`;
        return this.http.delete<void>(url, httpOptions);
    }

    getFilmById(id: number): Observable<Film> {
        const url = `${this.apiURL}/getbyid/${id}`;
        return this.http.get<Film>(url);
    }

    updateFilm(film: Film): Observable<Film> {
        return this.http.put<Film>(this.apiURL + "/updatefilm", film, httpOptions);
    }

    listGenres(): Observable<GenreWrapper> {
        return this.http.get<GenreWrapper>(this.apiURLGenre);
    }

    searchByGenre(genreID: number): Observable<Film[]> {
        const url = `${this.apiURL}/filmsGenre/${genreID}`;
        return this.http.get<Film[]>(url);
    }

    searchByTitle(title: string): Observable<Film[]> {
        const url = `${this.apiURL}/filmsByName/${title}`;
        return this.http.get<Film[]>(url);
    }

    addGenre(genre: Genre): Observable<Genre> {
        return this.http.post<Genre>(this.apiURLGenre, genre, httpOptions);
    }

    updateGenre(genre: Genre): Observable<Genre> {
        const url = `${this.apiURLGenre}/${genre.genreID}`;
        return this.http.put<Genre>(url, genre, httpOptions);
    }

    // Search with pagination & sorting
    searchFilmsPaged(
        title: string,
        genreID: number | null,
        page: number,
        size: number,
        sortBy: string,
        sortDir: string
    ): Observable<FilmPage> {
        let params = new HttpParams()
            .set('page', page)
            .set('size', size)
            .set('sortBy', sortBy)
            .set('sortDir', sortDir);
        if (title && title.trim()) {
            params = params.set('title', title.trim());
        }
        if (genreID) {
            params = params.set('genreID', genreID);
        }
        return this.http.get<FilmPage>(`${this.apiURL}/search`, { params });
    }

    // Wallet
    getWallet(): Observable<Wallet> {
        return this.http.get<Wallet>(`${this.apiURL}/wallet`);
    }

    topUpWallet(amount: number): Observable<Wallet> {
        return this.http.post<Wallet>(`${this.apiURL}/wallet/topup`, { amount }, httpOptions);
    }

    getWalletTransactions(): Observable<WalletTransaction[]> {
        return this.http.get<WalletTransaction[]>(`${this.apiURL}/wallet/transactions`);
    }

    // Rentals & Cloudflare R2 watch link
    rentFilm(filmID: number, days: number): Observable<Rental> {
        return this.http.post<Rental>(`${this.apiURL}/rentals`, { filmID, days }, httpOptions);
    }

    getMyRentals(): Observable<Rental[]> {
        return this.http.get<Rental[]>(`${this.apiURL}/rentals/my`);
    }

    getWatchLink(rentalID: number): Observable<WatchLinkResponse> {
        return this.http.get<WatchLinkResponse>(`${this.apiURL}/rentals/${rentalID}/watch-link`);
    }

    // Reviews
    getFilmReviews(filmID: number): Observable<ReviewResponse> {
        return this.http.get<ReviewResponse>(`${this.apiURL}/reviews/film/${filmID}`);
    }

    addReview(filmID: number, rating: number, comment: string): Observable<Review> {
        return this.http.post<Review>(`${this.apiURL}/reviews/film/${filmID}`, { rating, comment }, httpOptions);
    }

    deleteReview(reviewID: number): Observable<void> {
        return this.http.delete<void>(`${this.apiURL}/reviews/${reviewID}`);
    }

    // Favorites
    getMyFavorites(): Observable<Film[]> {
        return this.http.get<Film[]>(`${this.apiURL}/favorites`);
    }

    toggleFavorite(filmID: number): Observable<{ favorite: boolean }> {
        return this.http.post<{ favorite: boolean }>(`${this.apiURL}/favorites/toggle/${filmID}`, {}, httpOptions);
    }

    checkFavorite(filmID: number): Observable<{ favorite: boolean }> {
        return this.http.get<{ favorite: boolean }>(`${this.apiURL}/favorites/check/${filmID}`);
    }
}
