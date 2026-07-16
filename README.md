# Marketplace — E-Commerce Product Multi-Filter Sidebar

A full-stack reference implementation of a high-traffic marketplace browsing
interface: a sticky sidebar with category, price-range, and star-rating
filters, combined with a sortable product inventory grid — all filtering,
sorting, and validation logic living entirely on the backend.

```
┌───────────────────────┐        HTTP / JSON        ┌──────────────────────────┐
│  React + Vite (SPA)   │ ─────────────────────────▶ │  Spring Boot 3 (Java 21) │
│  presentation only     │ ◀───────────────────────── │  filtering / sorting /   │
│                        │                            │  validation / business  │
└───────────────────────┘                            └──────────────┬───────────┘
                                                                      │
                                                                      ▼
                                                              ┌───────────────┐
                                                              │    MySQL      │
                                                              └───────────────┘
```

---

## Tech Stack

| Layer     | Technology                                   |
|-----------|-----------------------------------------------|
| Frontend  | React 18, Vite 5, plain CSS (no UI framework) |
| Backend   | Spring Boot 3.3, Java 21, Spring Data JPA      |
| Database  | MySQL 8                                        |
| Build     | Maven (backend), npm (frontend)                |

---

## Architecture

The backend follows a strict **clean layering** discipline:

```
Controller  →  Service  →  Repository  →  Entity
   │              │             │
   │              └── business logic, validation, sorting
   │                  (ProductServiceImpl, ProductSpecificationBuilder)
   └── thin HTTP adapter — parses query params, delegates, returns DTOs
```

- **`entity/`** — JPA entities (`Product`), persistence model only.
- **`repository/`** — `ProductRepository`, extends `JpaRepository` +
  `JpaSpecificationExecutor` for dynamic combinatorial queries.
- **`service/`** — `ProductService` (interface) / `ProductServiceImpl`
  (implementation). Owns *all* filtering, sorting, and validation logic.
  `ProductSpecificationBuilder` builds the AND-ed ("intersect") filter
  predicate from the active criteria.
- **`controller/`** — `ProductController`. Translates query parameters into a
  `ProductFilterRequest` and delegates to the service. No business logic.
- **`dto/`** — request/response shapes decoupled from the entity.
- **`exception/`** — `GlobalExceptionHandler` (`@RestControllerAdvice`)
  centralizes error handling into one consistent JSON error contract.
- **`config/`** — `CorsConfig` (externalized allowed origins) and
  `DataSeeder` (demo inventory seed data).
- **`enums/`** — `SortOption`, the single source of truth for valid sort
  codes and their server-side meaning.

All services use **constructor injection** (no field injection).

The frontend is intentionally "dumb": it holds UI state (which checkboxes
are ticked, slider position, selected sort) and renders whatever the API
returns. It performs **no** filtering, sorting, or validation of its own —
every state change re-queries the backend, which is the single source of
truth for what counts as a match and in what order results are presented.

---

## API Reference

### `GET /api/products`

Returns products matching the active filter combination, sorted per
`sortBy`.

| Query param   | Type            | Required | Notes                                              |
|---------------|-----------------|----------|-----------------------------------------------------|
| `categories`  | comma-separated | no       | e.g. `Electronics,Footwear`                          |
| `minPrice`    | decimal         | no       | inclusive lower bound                                |
| `maxPrice`    | decimal         | no       | inclusive upper bound                                |
| `minRating`   | integer (1–5)   | no       | product rating must be ≥ this value                  |
| `sortBy`      | string          | no       | `default` \| `price_asc` \| `price_desc` \| `top_rated` |

Leaving every parameter out returns the full, unfiltered inventory in its
default order — this is the "graceful null handling" requirement.

**Response `200`:**
```json
{
  "products": [
    {
      "id": 1,
      "name": "Wireless Noise-Cancelling Headphones",
      "category": "Electronics",
      "price": 149.99,
      "rating": 4.5,
      "imageUrl": "https://picsum.photos/seed/headphones/400/300",
      "description": "Over-ear headphones with active noise cancellation.",
      "stock": 25
    }
  ],
  "totalCount": 1
}
```

**Response `400`** (e.g. `minPrice > maxPrice`, invalid `sortBy`, `minRating` out of range):
```json
{
  "timestamp": "2026-07-16T10:15:30",
  "status": 400,
  "error": "Bad Request",
  "message": "minPrice cannot be greater than maxPrice",
  "path": "/api/products"
}
```

### `GET /api/products/categories`

Returns the distinct list of category names present in the inventory, used
to render the sidebar checklist dynamically (no hardcoded categories on the
frontend).

```json
["Apparel", "Books", "Electronics", "Footwear", "Home & Kitchen"]
```

---

## Running the Project

### Prerequisites

- Java 21 (JDK)
- Maven 3.9+ (or use the included wrapper if you generate one via `mvn -N wrapper:wrapper`)
- Node.js 18+ and npm
- MySQL 8 running locally (or reachable)

### 1. Database

Create a MySQL user/credentials you want the app to use, or simply rely on
the default `root`/`root` in `application.properties`. The schema and
database (`ecommerce_db`) are created automatically on first run
(`createDatabaseIfNotExist=true`, `ddl-auto=update`) — no manual SQL needed.

If your MySQL credentials differ, edit:
```
backend/src/main/resources/application.properties
```
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/ecommerce_db?createDatabaseIfNotExist=true&useSSL=false&serverTimezone=UTC
spring.datasource.username=root
spring.datasource.password=root
```

### 2. Backend (Spring Boot)

```bash
cd backend
mvn spring-boot:run
```

The API starts on **http://localhost:8080**. On first startup,
`DataSeeder` populates the `products` table with ~25 demo products across
five categories (Electronics, Apparel, Footwear, Home & Kitchen, Books) if
the table is empty.

Verify it's up:
```bash
curl "http://localhost:8080/api/products?minRating=4&sortBy=top_rated"
```

### 3. Frontend (React + Vite)

```bash
cd frontend
npm install
npm run dev
```

The app starts on **http://localhost:5173** and talks to the backend at
`http://localhost:8080/api` by default. To point it elsewhere, copy
`.env.example` to `.env` and set `VITE_API_BASE_URL`.

### 4. Use it

Open **http://localhost:5173**, tick some categories, drag the price
slider, pick a minimum rating, and change the sort order — the grid updates
instantly on every interaction, no submit button required. Tighten the
filters until nothing matches to see the "No items match your criteria —
Reset filters" screen.

---

## Design Notes

- **Combinatorial filtering** is implemented via a JPA `Specification` that
  AND-s together only the criteria that are actually active — an
  unselected filter is never added to the predicate chain, so the "match
  everything" case falls out naturally rather than needing special-cased
  logic.
- **Filter-then-sort pipeline**: the service always resolves the
  `Specification` (filtering) first, then applies a `Sort` (presentation
  order) to the surviving result set — never the reverse.
- **Validation** lives in the service layer (`ProductServiceImpl.validateFilterRequest`)
  for cross-field business rules (e.g. `minPrice <= maxPrice`) and via
  `@Min`/`@Max` bean validation at the controller boundary for single-field
  constraints (e.g. `minRating` in `[1, 5]`).
- **CORS** origins are externalized to `application.properties`
  (`app.cors.allowed-origins`) rather than hardcoded, so dev and production
  origins can differ without a code change.
- **Error handling** is centralized in `GlobalExceptionHandler` so every
  error — validation failure, bad filter combination, unexpected exception
  — returns the same predictable JSON shape.

## Project Structure

```
.
├── backend/
│   ├── pom.xml
│   └── src/main/
│       ├── java/com/ecommerce/filter/
│       │   ├── ProductFilterServiceApplication.java
│       │   ├── entity/Product.java
│       │   ├── repository/ProductRepository.java
│       │   ├── service/
│       │   │   ├── ProductService.java
│       │   │   ├── ProductSpecificationBuilder.java
│       │   │   └── impl/ProductServiceImpl.java
│       │   ├── controller/ProductController.java
│       │   ├── dto/
│       │   │   ├── ProductFilterRequest.java
│       │   │   ├── ProductResponse.java
│       │   │   └── ProductListResponse.java
│       │   ├── enums/SortOption.java
│       │   ├── exception/
│       │   │   ├── GlobalExceptionHandler.java
│       │   │   ├── InvalidFilterException.java
│       │   │   ├── ResourceNotFoundException.java
│       │   │   └── ErrorResponse.java
│       │   └── config/
│       │       ├── CorsConfig.java
│       │       └── DataSeeder.java
│       └── resources/application.properties
└── frontend/
    ├── package.json
    ├── vite.config.js
    ├── index.html
    └── src/
        ├── main.jsx
        ├── App.jsx
        ├── api/productApi.js
        ├── components/
        │   ├── Sidebar/
        │   │   ├── Sidebar.jsx
        │   │   ├── CategoryFilter.jsx
        │   │   ├── PriceRangeFilter.jsx
        │   │   └── RatingFilter.jsx
        │   ├── ProductGrid/
        │   │   ├── ProductGrid.jsx
        │   │   ├── ProductCard.jsx
        │   │   └── EmptyState.jsx
        │   └── SortDropdown.jsx
        └── styles/index.css
```
