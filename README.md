# Movies Website (Spring Boot Microservices + Angular)

A movie catalog and rental web application built with two Spring Boot microservices (JWT authentication + films/rentals) and an Angular frontend.

## Project Structure

```
movies_website/
├── backend/
│   ├── films-service/    # Films, genres, rentals, wallet, reviews, favorites & R2 streaming (port 8080)
│   └── users-service/    # Users, roles, JWT login, registration & email verification (port 8081)
└── frontend/             # Angular 22 + Bootstrap 5 web app (port 4200)
```

## Main Features

- **Authentication & Roles**: Register with 6-digit email verification, login with JWT (`USER` / `ADMIN` roles).
- **Films & Genres**: Browse films with search, genre filtering, sorting, and pagination. Admins can add, edit, and delete films and genres.
- **Rentals & Video Streaming**: Rent a film for 1–90 days using your wallet balance and watch it in an HTML5 video player backed by Cloudflare R2 presigned URLs (with a built-in demo stream fallback if R2 credentials are not set).
- **Wallet**: Check balance, top up funds, and view transaction history (`RECHARGE` / `LOCATION`).
- **Reviews & Favorites**: Rate films (1–5), post comments, and save films to your favorites list.

## Prerequisites

- Java 17+ (Java 21 for `users-service`)
- MySQL running locally on port `3306` (`root` user, empty password — configurable in `application.properties`)
- Node.js & npm

## Running Locally

### 1. Users Microservice (port 8081)
```bash
cd backend/users-service
./mvnw spring-boot:run
```
Default seeded accounts (password: `123`):
- `admin` (ADMIN, USER)
- `nissaf` (USER)
- `yassine` (USER)

### 2. Films Microservice (port 8080)
```bash
cd backend/films-service
./mvnw spring-boot:run
```
Optional: set `cloudflare.r2.*` properties in `backend/films-service/src/main/resources/application.properties` to stream your own MP4 files from Cloudflare R2. If left blank, the app automatically falls back to `/films/api/stream/demo/...`.

### 3. Angular Frontend (port 4200)
```bash
cd frontend
npm install --legacy-peer-deps
npm start
```
Open `http://localhost:4200` in your browser.
