# Fraud Detection System for Payments

Industrial-level payment fraud detection built by Arun Naik (B.Tech CSE, NIT Kurukshetra 2026).
Angular frontend + Spring Boot backend. Day 1: rules engine, API skeleton, dashboard UI code.

## Problem
Payment companies must decide in milliseconds: allow, review, or block a transaction.
Fraud signals: unusually high amount, many transactions in a short time (velocity),
unusual location, new device, risky merchant category.

## Architecture
```
Angular Dashboard (4200)
  -> REST API Spring Boot (8080)
       -> FraudRulesEngine (risk score 0-100)
       -> PostgreSQL (users, transactions, alerts)
       -> Redis (velocity counters, rate limiting) [roadmap]
       -> ML / GenAI explanation service [roadmap]
```

## Features roadmap
- Day 1 (done): rules engine, risk score, ALLOW/REVIEW/BLOCK, unit tests, dashboard UI code, docker-compose
- Day 2: PostgreSQL persistence with Spring Data JPA, transaction history API
- Day 3: Angular dashboard wired to live API, charts
- Day 4: Redis velocity checks, JWT auth, role-based admin review
- Day 5: ML risk model + GenAI explanation ("why was this blocked?")
- Day 6: Docker, tests, deployment, system-design write-up

## College subjects connected
DBMS (schema, indexing), Computer Networks (REST, latency), Operating Systems
(concurrency), DSA (rules, scoring), ML (risk model), Cyber Security (fraud, auth),
Software Engineering (layered architecture, testing).

## Run instructions
Backend (needs Java 17+ and Maven):
```
cd backend && mvn spring-boot:run
# POST http://localhost:8080/api/transactions/check
```
Frontend (needs Node 18+):
```
cd frontend && npm install && npm start   # http://localhost:4200
```
Database/cache:
```
docker compose up -d   # PostgreSQL 5432, Redis 6379
```
Tests:
```
cd backend && mvn test
```

## Interview explanation (2-3 lines)
"I built a payment fraud detection system with Angular and Spring Boot. Every transaction
gets a risk score from a rules engine checking amount, velocity, location and device, and
the system decides ALLOW, REVIEW or BLOCK. The design is layered so I can add Redis velocity
checks and an ML model without changing the API."
