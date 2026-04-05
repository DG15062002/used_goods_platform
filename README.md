# UsedGoods Platform (MVP Slice)

This repository is a scalable starter backend for a used-goods marketplace.

## Narrowed MVP Scope

To avoid building an unbounded marketplace on day one, this starter focuses on:

- Phones
- Laptops
- Furniture

These categories balance demand, repeatable metadata, and manageable fraud/risk controls.

## Why This Slice

- High transaction volume potential
- Structured attributes improve search relevance
- Easier AI-assisted pricing than highly niche categories

## Current Service

- `catalog-service`: listing creation and search/filter APIs
  - layered with domain/application/ports/adapters
  - ready for future split into microservices

## Next Planned Services

- `pricing-ai-service` (asynchronous valuation and recommendations)
- `inventory-event-service` (Kafka/RabbitMQ event publishing)
- `search-read-service` (cache-heavy low-latency reads)

## Run (catalog-service)

```bash
cd services/catalog-service
./mvnw spring-boot:run
```

If Maven wrapper is unavailable in your environment, use:

```bash
mvn spring-boot:run
```

### Web UI (same service)

Static UI is served from `catalog-service` at **http://localhost:8081/** (create listings and browse with filters). Files: `services/catalog-service/src/main/resources/static/`.
