import { Film } from './film.model';

export interface FilmPage {
    content: Film[];
    totalElements: number;
    totalPages: number;
    number: number;
    size: number;
}
