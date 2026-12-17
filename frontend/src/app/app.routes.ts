import { Routes } from '@angular/router';
import { Films } from './films/films';
import { AddFilm } from './add-film/add-film';
import { UpdateFilm } from './update-film/update-film';
import { SearchByGenre } from './search-by-genre/search-by-genre';
import { SearchByName } from './search-by-name/search-by-name';
import { ListGenres } from './list-genres/list-genres';
import { Login } from './login/login';
import { Forbidden } from './forbidden/forbidden';
import { filmGuard } from './guards/film.guard';
import { RegisterComponent } from './register/register';
import { VerifEmailComponent } from './verif-email/verif-email';
import { FilmDetails } from './film-details/film-details';
import { MyRentals } from './my-rentals/my-rentals';
import { WalletComponent } from './wallet/wallet';
import { Favorites } from './favorites/favorites';

export const routes: Routes = [
    { path: "films", component: Films },
    { path: "film-details/:id", component: FilmDetails },
    { path: "my-rentals", component: MyRentals },
    { path: "wallet", component: WalletComponent },
    { path: "favorites", component: Favorites },
    { path: "add-film", component: AddFilm, canActivate: [filmGuard] },
    { path: "update-film/:id", component: UpdateFilm, canActivate: [filmGuard] },
    { path: "search-by-genre", component: SearchByGenre },
    { path: "search-by-name", component: SearchByName },
    { path: "list-genres", component: ListGenres },
    { path: "login", component: Login },
    { path: "register", component: RegisterComponent },
    { path: "verifEmail", component: VerifEmailComponent },
    { path: "app-forbidden", component: Forbidden },
    { path: "", redirectTo: "films", pathMatch: "full" }
];
