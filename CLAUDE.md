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
├── infrastructure/ # JPA entities, repository/projection adapters (depends on application + domain)
└── interface/      # Controllers, Spring configuration (depends on all layers)
```

Services:
- `user-api` - User management
- `consultation-api` - Consultation handling
- `payment-api` - Payment processing
- `dispensing-api` - Dispensing operations
- `delivery-api` - Delivery tracking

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
- **Output Ports**: Repository and Projection interfaces in `application/port/outbound/`
- **Adapters**: JPA implementations in `infrastructure/persistence/` using Kotlin JDSL
- **Exception handling**: Use `BusinessException(ErrorCode.XXX)` from common module
- **Services**: Implement input ports, use constructor injection, `@Transactional(readOnly = true)` at class level

### Tech Stack

- Kotlin 2.0.21, Java 17
- Spring Boot 3.5.0
- JPA with Kotlin JDSL for type-safe queries
- PostgreSQL (runtime), H2 (tests)
- Testing: JUnit 5, MockK, Kotest assertions, Testcontainers

### Code Style

- ktlint enforced (max line length: 150)
- detekt for static analysis
- JaCoCo with 80% branch coverage requirement
