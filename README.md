# Fraud Detection System for Payments

Hi, I am Arun Naik, B.Tech CSE from NIT Kurukshetra (2026). I built this project
to learn how real payment companies stop fraud. When a user makes a payment,
the system checks it in milliseconds and decides: **ALLOW, REVIEW, or BLOCK**.

Angular frontend + Spring Boot backend + PostgreSQL + Redis.

## What it does
- Register / login with JWT token, passwords hashed with BCrypt
- Every protected API checks the Bearer token (JwtAuthenticationFilter)
- Check a payment: risk score 0-100 from amount, velocity, location, device, merchant
- Every transaction saved in PostgreSQL with its decision
- Risky payments create an alert for admin to approve or block.
  Alert APIs are ADMIN only (`hasRole("ADMIN")` in SecurityConfig):
  a normal USER gets 403, so nobody can approve their own fraud alert
- Redis counts transactions per hour (velocity check)
- Simple human explanation: "We blocked this payment because..."
- One clean error shape for every API (`ApiError`), and validation
  on transaction and alert requests so bad input is rejected early
- Angular dashboard with stats, bar chart, transactions table, alerts page
- Transaction and alert lists are paginated (`?page=0&size=20`,
  size capped at 50) so one API call never pulls the whole table;
  the reply is a `PagedResponse` with content, totalPages, hasNext
- `GET /api/users/me` returns your own profile. The email is read
  from the JWT, never from the URL, so nobody can change an id in
  the address to read another user's profile (IDOR protection)
- When a payment is BLOCKED, a notification is saved for that user
  with the reason in simple words (`GET /api/notifications/me`,
  `POST /api/notifications/{id}/read`). ALLOW payments send nothing,
  so normal payments do not spam the user. Today it is an in-app
  message in the database; real email/SMS can plug in later
- Transaction list can be filtered by decision, for example
  `GET /api/transactions?decision=BLOCK&page=0&size=20`. No decision
  means show all. A wrong decision value gives a clean 400 error,
  so the dashboard never silently shows the wrong rows
- Alert list can be filtered by status, for example
  `GET /api/alerts?status=APPROVED&page=0&size=20` (ADMIN only).
  No status means OPEN alerts, so admin first sees work still
  waiting. A wrong status value gives a clean 400 error

## Services in this project
1. **Auth Service** - register, login, JWT, roles USER/ADMIN
2. **Transaction Service** - take payment, score it, save it
3. **Fraud Detection Service** - rules engine, risk score, ALLOW/REVIEW/BLOCK
4. **Alert Service** - admin review of risky payments
5. **User/Profile Service** - `GET /api/users/me`, identity from the JWT
6. **Velocity Service** - Redis counter per user per hour
7. **Notification Service** - message to the user when a payment is blocked
8. **Explanation Service** - GenAI-style simple explanation (rule-based today,
   an LLM can be plugged in later without changing the API)

## DTOs - why?
DTO means Data Transfer Object. Frontend sends a DTO like `LoginRequest`,
backend replies with a DTO like `LoginResponse`. We never send the database
entity directly, so password hash and internal fields never leak.
DTOs here: RegisterRequest, LoginRequest, LoginResponse, UserResponse,
TransactionResponse, AlertResponse, AlertReviewRequest, DashboardStats.
Validation annotations (@Email, @Size, @NotBlank) reject bad input early.

## Architecture
```
Angular (4200) -> Spring Boot REST API (8080)
                    -> AuthService + JwtService
                    -> TransactionService -> FraudRulesEngine
                    -> PostgreSQL (users, transactions, alerts)
                    -> Redis (velocity counters)
                    -> ExplanationService (simple words)
```

## Build progress
- Day 1: rules engine, risk score, ALLOW/REVIEW/BLOCK, dashboard UI, docker-compose
- Day 2: Auth service, DTOs with validation, BCrypt, JWT, SecurityConfig, Angular login/register
- Day 3: Transaction entity + repository, PostgreSQL saving, history + stats API
- Day 4: Fraud service connected end-to-end, Alert service + admin review API
- Day 5: Angular live dashboard (stats, chart, table), alerts page with approve/block
- Day 6: Redis velocity service, explanation service, Dockerfiles, full docker-compose, tests
- 22 Dec: global error handling (`GlobalExceptionHandler` + `ApiError` DTO),
  `@Valid` on transaction check and alert review, DSA practice (see `dsa/`)
- 23 Dec: alert APIs locked to ADMIN role only, DSA Container With Most
  Water (two pointers, see `dsa/`)
- 24 Dec: pagination for transactions and alerts (`PagedResponse` DTO,
  page/size params, size capped at 50, bad values give a clean 400),
  Angular service unwraps the page, DSA Valid Parentheses (stack)
- 25 Dec: User/Profile service, `GET /api/users/me` reads the email
  from the JWT so a user can only see their own profile (no id in
  the URL to change), unit test for it, DSA Merge Intervals (sort + scan)
- 26 Dec: Notification service - a blocked payment saves one clear
  in-app message for that user, list + mark-as-read APIs read the
  email from the JWT and check ownership, unit tests, DSA 3Sum
  (sort + two pointers)
- 31 Dec: filter transactions by decision (ALLOW, REVIEW or BLOCK)
  with pagination still working, Angular service can pass the
  decision, unit test for the filter value, DSA Group Anagrams
  (sorted letters as a hash map key)
- 1 Jan: filter alerts by status (OPEN, APPROVED or BLOCKED),
  no status still means OPEN, Angular service can pass the status,
  unit test for the filter value, DSA Top K Frequent Elements
  (count with a hash map, then sort by count)

## College subjects connected
DBMS (tables, JPA, indexing), Computer Networks (REST, JWT, latency),
Operating Systems (concurrency, stateless server), DSA (rules, scoring),
ML (future risk model), Cyber Security (auth, hashing, fraud),
Software Engineering (layered architecture, DTOs, testing).

## Run it
Everything with Docker:
```
docker compose up --build
# Frontend http://localhost:4200 , Backend http://localhost:8080
```
Or manually (Java 17+, Maven, Node 18+):
```
docker compose up -d postgres redis
cd backend && mvn spring-boot:run
cd frontend && npm install && npm start
```
Set `JWT_SECRET` env var in production. The default secret is dev-only.

## API examples
```
POST /api/auth/register   {email, fullName, password, homeLocation}
POST /api/auth/login      {email, password}  -> {token, user}
POST /api/transactions/check   (Bearer token) -> risk score + decision + explanation
GET  /api/transactions?page=0&size=20   one page of transactions
GET  /api/transactions?decision=BLOCK&page=0&size=20   only blocked ones
GET  /api/transactions/stats   dashboard numbers
GET  /api/alerts?page=0&size=20         one page of open alerts (ADMIN only)
POST /api/alerts/{id}/review   {action: "APPROVE" | "BLOCK"} (ADMIN only)
GET  /api/users/me             your own profile, from the JWT (Bearer token)
GET  /api/notifications/me     my notifications, newest first
POST /api/notifications/{id}/read   mark my notification as read
```

## Tests
```
cd backend && mvn test
```
Rules engine, JWT, explanation, global error handler, pagination,
user profile, notification, decision filter and alert status filter tests included.
Honest status: Java/Maven were not available on the machine where the
22 Dec-1 Jan changes were written, so `mvn test` still needs to be run once
Java 17 and Maven are installed. The DSA tests run with Node:
`node --test dsa/*.test.js` (41 tests, passing on 1 Jan).

## Interview explanation (2-3 lines)
"I built a payment fraud detection system with Angular and Spring Boot.
Users login with JWT, every transaction gets a risk score from a rules engine
checking amount, velocity in Redis, location and device, and the system
decides ALLOW, REVIEW or BLOCK, saves it in PostgreSQL and raises an alert
for admin review, with a simple explanation of why."
