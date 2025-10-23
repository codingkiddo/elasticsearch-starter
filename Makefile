.PHONY: up down seed app

up:
	cd elasticsearch-dev && docker compose up -d

down:
	cd elasticsearch-dev && docker compose down -v

seed:
	cd elasticsearch-dev && ./scripts/setup-index.sh

app:
	cd spring-boot-elastic && mvn spring-boot:run
