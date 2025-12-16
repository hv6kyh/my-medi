# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## Build and Development Commands

```bash
# Build the entire project
./gradlew build

# Run unit tests only (excludes integration and archunit tests)
./gradlew unitTest

# Run integration tests only
./gradlew integrationTest

# Run ArchUnit tests only
./gradlew archunitTest

# Run a specific module's tests
./gradlew :user-api-application:unitTest

# Lint code with ktlint
./gradlew ktlintCheck

# Auto-format code with ktlint
./gradlew ktlintFormat

# Run detekt static analysis
./gradlew detekt

# Run a service locally (interface modules only)
./gradlew :user-api-interface:localRun                    # Default port 8080
./gradlew :user-api-interface:localRun -Pport=8081        # Custom port

# Full check (ktlint + unit tests)
./gradlew check
```

## Project Architecture

This is a Kotlin/Spring Boot multi-module microservices project using **Clean Architecture** with three-layer separation per service.

### Module Structure

Each API service follows the same pattern:
```
{service}-api/
├── domain/         # Pure domain models, enums (no Spring dependencies)
├── application/    # Use cases (ports), services, DTOs (depends on domain)
├── infrastructure/ # JPA entities, repository/projection adapters, messaging adapters (depends on application + domain)
└── interface/      # Controllers, Kafka listeners, Spring configuration (depends on all layers)
```

Services:
- `user-api` - User management (port 8080)
- `consultation-api` - Consultation handling (port 8080)
- `payment-api` - Payment processing (port 8081)
- `dispensing-api` - Dispensing operations (port 8082)
- `delivery-api` - Delivery tracking (port 8083)

Shared module:
- `common` - Base entities, exceptions (ErrorCode enum), shared utilities

### Dependency Flow

```
interface → infrastructure → application → domain
                    ↓             ↓
                  common        common
```

Domain modules have no Spring dependencies. Application modules define ports (interfaces) and use Spring for `@Service` and `@Transactional`. Infrastructure modules implement adapters using JPA/JDSL. Interface modules are Spring Boot applications.

### Key Patterns

- **Domain models**: Immutable data classes with behavior methods returning new instances via `copy()`
- **Input Ports**: UseCase interfaces in `application/port/inbound/` (e.g., `CreateUserUseCase`)
- **Output Ports**: Repository, Projection, and EventPublisher interfaces in `application/port/outbound/`
- **Adapters**: JPA implementations in `infrastructure/persistence/`, Kafka implementations in `infrastructure/messaging/`
- **Exception handling**: Use `BusinessException(ErrorCode.XXX)` from common module
- **Services**: Implement input ports, use constructor injection, `@Transactional(readOnly = true)` at class level

## Event-Driven Architecture (Kafka Choreography)

This project uses **Choreography pattern** for distributed transactions via Apache Kafka.

### Event Flow (Happy Path)

```
ConsultationCompleted → PaymentPaid(CONSULTATION_FEE)
    → DispensingPriceConfirmed → PaymentPaid(DISPENSING_FEE)
    → DispensingCompleted → DeliveryStarted → DeliveryCompleted
```

### Kafka Topics

| Topic | Publisher | Subscribers |
|-------|-----------|-------------|
| `consultation-events` | consultation-api | payment-api |
| `payment-events` | payment-api | dispensing-api |
| `dispensing-events` | dispensing-api | payment-api, delivery-api |
| `delivery-events` | delivery-api | (notifications) |

### Event Structure

Each service independently defines its own events and DTOs (no shared event classes):
```
{service}-api/infrastructure/.../messaging/
├── event/           # Outbound events (e.g., ConsultationCompletedEvent.kt)
├── dto/             # Inbound message DTOs (e.g., PaymentPaidMessage.kt)
└── {Service}EventPublisherAdapter.kt

{service}-api/interface/.../messaging/
└── {Event}Listener.kt   # Kafka listeners
```

### Payment Service Abstraction

Payment service is abstracted to handle any payment type via `referenceType` and `referenceId`:
- `PaymentReferenceType`: `CONSULTATION_FEE`, `DISPENSING_FEE`
- Single `ProcessPaymentUseCase.processPayment()` handles all payment types
- `PaymentPaidEvent` includes `referenceType` and `referenceId` for downstream filtering

### Key Fields for Event Correlation

- `correlationId`: Tracks the entire consultation flow (usually consultationId as string)
- `referenceType`: Identifies what the payment is for
- `referenceId`: ID of the referenced entity (consultationId or dispensingId)

### Tech Stack

- Kotlin 2.0.21, Java 17
- Spring Boot 3.5.0
- Spring Kafka 3.3.2
- JPA with Kotlin JDSL for type-safe queries
- PostgreSQL (runtime), H2 (tests)
- Testing: JUnit 5, MockK, Kotest assertions, Testcontainers (Kafka)

### Code Style

- ktlint enforced (max line length: 150)
- detekt for static analysis
- JaCoCo with 80% branch coverage requirement
