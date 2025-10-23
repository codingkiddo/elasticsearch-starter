# Elasticsearch Starter (Docker + Spring Boot)

This bundle includes:
- `elasticsearch-dev/` — Docker Compose for Elasticsearch + Kibana
- `spring-boot-elastic/` — Spring Boot 3 app using Spring Data Elasticsearch

## Quickstart

1) Start Elasticsearch + Kibana
```bash
cd elasticsearch-dev
docker compose up -d
./scripts/setup-index.sh
```

2) Run Spring Boot app
```bash
cd ../spring-boot-elastic
mvn spring-boot:run
```

3) Try the API
```bash
curl -X POST localhost:8080/events -H 'Content-Type: application/json' -d '{
  "userId":"u3","category":"purchase","text":"bought Wi-Fi 7 mesh","amount":22999.00
}'
curl localhost:8080/events
curl 'localhost:8080/events/search?q=mesh'
```
