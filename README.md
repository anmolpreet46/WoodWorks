# Mohali Woodworks

An estimate and billing app for a small furniture workshop. Customers pick furniture, enter sizes and wood, see live prices, and save an estimate as a PDF. The owner manages woods, furniture, the rate card, discounts and extra charges from a secured admin page.

**Live demo:** https://woodworks-i6jk.onrender.com
**API docs (Swagger):** https://woodworks-i6jk.onrender.com/swagger-ui.html

> Hosted on a free plan, so the first visit after a quiet period can take about 30 seconds to wake up.

---

## Features

**Customer side**
- Browse doors, windows, cupboards and kitchens
- Enter length, width, wood and style, and get a live price
- Cart kept in the browser; the estimate is saved to the database only on "Save"
- Identical cart lines are merged into one line with a combined quantity
- Download the saved estimate as a PDF
- Oversize items show a "custom order" message with a WhatsApp button

**Admin side** (login required)
- Add, edit and delete woods and furniture
- Maintain the rate card (price tiers by size and wood)
- Add extra charges and a discount to any estimate

## Pricing logic

- **Tier pricing** (doors, windows): a fixed price for each size band and wood. The smallest band that fits the item is used; anything larger is a custom order.
- **Area pricing** (cupboards, kitchens): rate × length × width × quantity, with a higher rate when both sides are finished.
- All money is handled with `BigDecimal`, rounded to 2 decimals (HALF_UP).
- Final price = total − discount (a missing discount counts as 0).

## Tech stack

| Area | Tools |
|---|---|
| Backend | Java 25, Spring Boot 4, Spring Web MVC, Spring Data JPA / Hibernate |
| Security | Spring Security, BCrypt, role-based access (ADMIN) for all write endpoints |
| Database | MySQL (Aiven in production), H2 in-memory for tests |
| Docs | springdoc-openapi (Swagger UI) |
| PDF | OpenPDF |
| Testing | JUnit 5, Mockito, MockMvc |
| DevOps | Docker (multi-stage build), Render |
| Frontend | Plain HTML, CSS and JavaScript |

## Architecture

```
Browser (customer / admin)
        │  HTTPS
        ▼
Render ── Docker container ── Spring Boot app
            Spring Security   → checks admin login on write endpoints
            Controllers       → REST endpoints under /api
            Services          → pricing, estimates, PDF
            Repositories (JPA)
        │
        ▼
Aiven MySQL (private, password + SSL)
```

Validation errors, missing records and custom orders are mapped to clean HTTP responses (400 / 404 / 409) by a global exception handler.

## Tests

11 tests, covering:
- Price calculation: area pricing, both-sides pricing, tier selection, no matching tier
- Estimate logic: merging identical lines, final price with and without a discount
- Controllers: a 200 response, a 404 for a missing estimate, and an unauthenticated POST rejected with 401
- Application context loading

Run them with:

```
mvn test
```

## Running locally

Requirements: Java 25, Maven, and MySQL with a `woodworks` database.

Secrets are never stored in the code. They are passed as environment variables:

| Variable | Purpose |
|---|---|
| `DB_PASSWORD` | Password of the MySQL user in `application.properties` |
| `ADMIN_PASSWORD` | Password for the `admin` login (set on every start) |

```
mvn spring-boot:run
```

Then open `http://localhost:8080`. The admin page is at `/admin/index.html`.

### With Docker

```
docker build -t woodworks .
docker run -p 8080:8080 \
  -e DB_PASSWORD=... \
  -e ADMIN_PASSWORD=... \
  -e SPRING_DATASOURCE_URL=jdbc:mysql://host.docker.internal:3306/woodworks \
  woodworks
```

## Deployment

Render builds the image straight from the `Dockerfile` in this repo on every push. The database URL, username and passwords are set as environment variables in Render, and the MySQL database runs on Aiven's free plan.

## Screenshots

_Add screenshots here: customer page, cart with prices, admin page, PDF estimate._

## Roadmap

- Phone OTP for returning customers
- GitHub Actions to run the tests on every push
- Flyway migrations
