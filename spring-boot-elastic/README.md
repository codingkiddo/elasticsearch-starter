# Spring Boot + Elasticsearch (Spring Data) Demo

## Prerequisites
- Java 21
- Maven 3.9+
- Elasticsearch dev stack running from `../elasticsearch-dev`

## Run
```bash
mvn spring-boot:run
```

The app will connect to `http://localhost:9200` and expose REST endpoints:

- `POST /events` — create an event (JSON body)
- `GET /events` — list all events
- `GET /events/category/{category}` — filter by category
- `GET /events/search?q=term` — naive text search on `text` field

> Tip: Create the `dev-events` index first with the mapping via `../elasticsearch-dev/scripts/setup-index.sh`.
