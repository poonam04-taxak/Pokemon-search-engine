# Pokemon Search Engine (Pokedex)

A simple full-stack Pokemon search application built using Spring Boot, React, and Redis.

The application allows users to search Pokemon by name, fetch details from the PokeAPI, and improve performance using Redis caching.

---

# Features

- Search Pokemon by name
- Fetch data from external PokeAPI
- Redis caching for repeated searches
- Cache expiry support
- RESTful APIs
- Error handling
- Loading spinner in frontend
- Responsive UI

---

# Tech Stack

## Backend
- Java 17
- Spring Boot
- Spring Web
- Spring Data Redis
- Maven

## Frontend
- React
- Axios
- CSS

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
- LRU eviction policy supported

---

# How to Run Locally

## Backend

```bash
cd backend
mvn spring-boot:run
```

Backend runs on:
```text
http://localhost:8080
```

---

## Frontend

```bash
cd frontend
npm install
npm start
```

Frontend runs on:
```text
http://localhost:3000
```

---

## Redis

Start Redis server locally:

```bash
redis-server
```

---


# Future Improvements

- Add search history
- Add Pokemon comparison
- Add favorite Pokemon feature
- Add pagination

---

# Author

Poonam Taxak
