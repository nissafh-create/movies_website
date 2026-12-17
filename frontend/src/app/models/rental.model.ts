import { Film } from './film.model';

export interface Rental {
    rentalID: number;
    username: string;
    film: Film;
    startDate: string;
    endDate: string;
    totalPrice: number;
    status: string;
}

export interface WatchLinkResponse {
    watchUrl: string;
    expiresAt: string;
    filmTitle: string;
    rentalId: number;
}
