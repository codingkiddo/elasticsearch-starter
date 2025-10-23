#!/usr/bin/env bash
set -euo pipefail

ES_URL="${ES_URL:-http://localhost:9200}"

echo "Creating index dev-events with mapping..."
curl -sS -X PUT "$ES_URL/dev-events" -H 'Content-Type: application/json' -d '{
  "settings": { "number_of_shards": 1, "number_of_replicas": 0 },
  "mappings": {
    "properties": {
      "id":          { "type": "keyword" },
      "ts":          { "type": "date" },
      "userId":      { "type": "keyword" },
      "category":    { "type": "keyword" },
      "text":        { "type": "text"    },
      "amount":      { "type": "scaled_float", "scaling_factor": 100 }
    }
  }
}' | jq .

echo "Bulk inserting sample documents..."
curl -sS -X POST "$ES_URL/dev-events/_bulk" -H 'Content-Type: application/x-ndjson' --data-binary @scripts/bulk-sample.ndjson | jq .
