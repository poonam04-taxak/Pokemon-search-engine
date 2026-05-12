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
## Sample Response
{
  "name": "pikachu",
  "height": 4,
  "weight": 60,
  "imageUrl": "https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/25.png",
  "abilities": [
    "static",
    "lightning-rod"
  ],
  "types": [
    "electric"
  ]
}

# Redis Caching

The application stores Pokemon responses in Redis to improve performance for repeated searches.

## Cache Features

- TTL based expiry
- Faster repeated queries
- Reduced external API calls
- LRU eviction policy support

---

## Cache Behaviour
First request → Data fetched from PokeAPI
Repeated request → Data served from Redis cache

# How to Run Locally
git clone <your-repository-url>
cd pokemon-search-engine 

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
## Redis Setup (Docker)

Run Redis using Docker:
docker run --name redis-container -p 6379:6379 -d redis


# Future Improvements

- Complete frontend UI
- Add search history
- Add Pokemon comparison
- Add favorite Pokemon feature

---

# Author

Poonam Taxak
