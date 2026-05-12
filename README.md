# Pokemon Search Engine (Pokedex)

A backend-focused Pokemon search application built using Spring Boot and Redis.

The application allows users to search Pokemon by name, fetch details from the external PokeAPI, and improve performance using Redis caching.

---

# Current Status

- Backend implementation completed
- Redis caching implemented
- Frontend is currently in progress

---

# Features Implemented

- Search Pokemon by name
- Fetch data from external PokeAPI
- Redis caching for repeated searches
- Cache expiry support
- RESTful APIs
- Global exception handling
- Input validation
- Logging support

---

# Tech Stack

## Backend
- Java 17
- Spring Boot
- Spring Web
- Spring Data Redis
- Maven

## Cache
- Redis

---

# Project Structure

```text
pokemon-search-engine/
│
├── backend/
├── frontend/
└── README.md
```

---

# API Endpoint

## Get Pokemon Details

```http
GET /api/pokemon/{name}
```

Example:

```http
GET /api/pokemon/pikachu
```

---

# Redis Caching

The application stores Pokemon responses in Redis to improve performance for repeated searches.

## Cache Features

- TTL based expiry
- Faster repeated queries
- Reduced external API calls
- LRU eviction policy support

---

# How to Run Locally

## Start Redis

```bash
redis-server
```

---

## Run Backend

```bash
cd backend
mvn spring-boot:run
```

Backend runs on:

```text
http://localhost:8080
```

---

# Future Improvements

- Complete frontend UI
- Add search history
- Add Pokemon comparison
- Add favorite Pokemon feature

---

# Author

Poonam Taxak
