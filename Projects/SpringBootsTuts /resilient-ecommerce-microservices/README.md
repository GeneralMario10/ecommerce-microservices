#  Distributed E-Commerce Microservices System

##  Overview

A fault-tolerant microservices-based e-commerce system built using **Spring Boot** and **Spring Cloud**.

The system simulates a real-world order processing workflow where services communicate synchronously using **OpenFeign**, and resilience patterns are applied using **Resilience4j** to prevent cascading failures.

This project focuses on building production-like backend architecture rather than simple CRUD operations.

---

##  Architecture

### Services

- **Order Service**
  - Orchestrates the order lifecycle
  - Handles stock reservation and payment coordination
  - Implements failure-aware workflow and compensation logic

- **Catalog Service**
  - Manages product inventory
  - Supports stock reservation and release

- **Payment Service**
  - Processes payments
  - Integrated with Retry & Circuit Breaker using Resilience4j

- **Vendor Service**
  - Manages vendor-related information

Each service follows the **Database-per-Service pattern** using MySQL to ensure loose coupling and data isolation.

---

##  Resilience & Fault Tolerance

Resilience patterns implemented using **Resilience4j**:

- ✅ Retry (for transient failures)
- ✅ Circuit Breaker (to prevent cascading failures)
- ✅ Fallback mechanism
- ✅ Compensation logic (release stock when payment fails)

### Failure Scenario Example

1. Order is created 
2. Stock is reserved in Catalog Service 
3. Payment Service fails 
4. Retry attempts are executed 
5. Circuit Breaker opens if failures persist 
6. Fallback is triggered 
7. Reserved stock is released 
8. Order is marked as `FAILED`

This ensures system consistency even during partial failures.

---

## 🔍 Observability

- Correlation ID logging across services
- Structured logs for easier debugging
- Clear log tracing of order lifecycle and failure scenarios

---

## 🧪 Testing

Unit tests were implemented using:

- **JUnit 5**
- **Mockito**

Test coverage includes:

- Successful order creation flow
- Payment failure and compensation logic
- Verification of service interactions
- Validation of business state transitions

The tests focus on validating business logic and resilience behavior rather than framework internals.

---

## Tech Stack

- Java 17
- Spring Boot
- Spring Cloud
- OpenFeign
- Resilience4j
- MySQL
- JUnit 5
- Mockito

---

## Future Improvements

API Gateway integration

Centralized logging (ELK stack)

Distributed tracing (Zipkin)

Asynchronous communication using Kafka


##  How to Run

Each service can be started independently using:

```bash
mvn spring-boot:run
