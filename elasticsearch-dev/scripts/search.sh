#!/usr/bin/env bash
set -euo pipefail

ES_URL="${ES_URL:-http://localhost:9200}"

echo "Search for 'router' with category aggregation:"
curl -sS -X POST "$ES_URL/dev-events/_search" -H 'Content-Type: application/json' -d '{
  "query": { "match": { "text": "router" } },
  "aggs": { "by_category": { "terms": { "field": "category" } } }
}' | jq .
