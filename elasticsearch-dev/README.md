# Elasticsearch Dev Stack

This is a minimal, single-node Elasticsearch + Kibana setup for local development.

## Run

```bash
docker compose up -d
```

- Elasticsearch: http://localhost:9200
- Kibana: http://localhost:5601

> If running on Linux and ES fails due to mmap settings, run:
>
> ```bash
> sudo sysctl -w vm.max_map_count=262144
> ```

## Create index & sample data

Use the provided scripts to create a `dev-events` index and load some documents.

```bash
./scripts/setup-index.sh
./scripts/search.sh
```
