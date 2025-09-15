# Distributed Event-Driven Order Processing System

**Owner / Author**: Bishal Thakur
**Date**: September 16, 2025
**Version**: 1.0

## 1. Purpose / Overview
The Distributed Event-Driven Order Processing System is designed to enable a scalable, reliable, and high-performance backend platform for processing orders in real time. The system demonstrates advanced backend concepts such as microservices, asynchronous messaging, caching, NoSQL integration, and cloud deployment, aligning with modern enterprise-grade software requirements.

## 2. Objectives
- Build a scalable backend system capable of handling thousands of orders per second.
- Implement asynchronous processing of orders via messaging queues.
- Utilize caching mechanisms to improve performance of frequently accessed data.
- Store transactional data in relational databases and logs/audit in NoSQL for fast lookups.
- Provide search functionality using Elasticsearch for quick order/product retrieval.
- Deploy microservices in the cloud (AWS EC2/ECS) with Docker containers for production readiness.

## 3. Scope
### In Scope:
- Order Management Service (create, update, track orders)
- Inventory Service (update stock levels asynchronously)
- Payment Service (validate and process payments asynchronously)
- Event-driven architecture using Kafka/SQS
- Caching of frequently accessed data (Redis/Elasticache)
- Search using Elasticsearch
- Deployment on AWS cloud using Docker

### Out of Scope:
- Frontend UI beyond basic testing interfaces (optional)
- Complex fraud detection or analytics

## 4. Functional Requirements
| ID  | Feature             | Description                                                               | Priority |
|-----|---------------------|---------------------------------------------------------------------------|----------|
| FR1 | Order Placement     | Users can place orders via REST API; validates input and creates an order event | High     |
| FR2 | Inventory Update    | Inventory service consumes order events asynchronously and updates stock  | High     |
| FR3 | Payment Processing  | Payment service consumes order events, validates payments, updates order status | High     |
| FR4 | Event Queue         | Kafka or AWS SQS used for publishing and consuming order events asynchronously | High     |
| FR5 | Caching             | Frequently accessed data (e.g., product info) cached in Redis/Elasticache | Medium   |
| FR6 | Search              | Elasticsearch integration for searching orders/products efficiently       | Medium   |
| FR7 | Logging & Monitoring| All services log events; system monitors queue consumption and errors     | High     |
| FR8 | Cloud Deployment    | Dockerized services deployed on AWS EC2/ECS; supports scalability         | High     |

## 5. Non-Functional Requirements
- **Performance**: Handle ≥1000 orders/sec with <200ms latency for order placement.
- **Scalability**: Horizontal scaling via microservices.
- **Reliability**: Retry mechanisms for failed events; durable messaging queues.
- **Security**: JWT authentication for API endpoints; encrypted communication (HTTPS).
- **Maintainability**: Modular microservice architecture; version-controlled code in Git.
- **Observability**: Metrics collection (logs, queue status, latency) for monitoring.

## 6. System Architecture
### Components:
- **Order Service** (Spring Boot + Java)
  - REST API endpoints: `/orders`, `/orders/{id}`, `/orders/status`
  - Publishes order events to Kafka/SQS
- **Inventory Service** (Spring Boot + Java)
  - Consumes order events
  - Updates stock in MySQL/PostgreSQL
  - Writes cache for fast lookup
- **Payment Service** (Spring Boot + Java)
  - Consumes order events
  - Validates and processes payments
  - Updates order status
- **Message Queue** (Kafka/SQS)
  - Ensures asynchronous and decoupled communication between services
- **Cache Layer** (Redis/Elasticache)
  - Stores product details and stock counts for fast access
- **Database Layer**
  - **MySQL/PostgreSQL**: Stores transactional order data
  - **DynamoDB**: Stores logs and event metadata for high-speed queries
- **Search Layer** (Elasticsearch)
  - Indexes orders and products for fast search
- **Cloud Deployment**
  - Services containerized using Docker
  - Deployed on AWS EC2/ECS
  - Supports autoscaling

### High-Level Architecture Diagram:
`[Client/API] ---> [Order Service] ---> [Kafka/SQS] ---> [Inventory Service] ---> [MySQL/PostgreSQL]`
`                                                        ---> [Payment Service] ---> [MySQL/PostgreSQL]`

`[Cache Layer: Redis/Elasticache] <--- All Services`
`[Search Layer: Elasticsearch] <--- Inventory & Order Services`
`[Cloud Deployment: AWS EC2/ECS] ---> All Microservices`

## 7. Data Model
### Order Table (MySQL/Postgres)
- `order_id` (PK)
- `user_id`
- `product_id`
- `quantity`
- `price`
- `status` (PLACED, PAID, SHIPPED)
- `created_at` / `updated_at`

### Inventory Table (MySQL/Postgres)
- `product_id` (PK)
- `stock_count`
- `updated_at`

### DynamoDB (NoSQL for Logs/Events)
- `event_id` (PK)
- `order_id`
- `event_type` (ORDER_PLACED, PAYMENT_COMPLETED)
- `timestamp`

## 8. APIs (Example)
- `POST /orders` → Create a new order
- `GET /orders/{id}` → Retrieve order details
- `GET /orders/status/{id}` → Retrieve order status
- `GET /products/search?q=<query>` → Search products

## 9. Success Metrics
- Throughput ≥1000 orders/sec
- <200ms latency for order placement API
- Zero lost messages in queue under high load
- 99.9% uptime of deployed microservices
- 50% faster product lookup via caching and Elasticsearch