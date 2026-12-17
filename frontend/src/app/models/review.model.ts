import { Film } from './film.model';

export interface Review {
    reviewID: number;
    username: string;
    film?: Film;
    rating: number;
    comment: string;
    createdAt: string;
}

export interface ReviewResponse {
    reviews: Review[];
    averageRating: number;
    count: number;
}
