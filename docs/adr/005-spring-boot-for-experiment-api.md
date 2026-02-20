# ADR 005: Spring Boot for Experiment API

## Status
Accepted

## Context
The experiment platform needs REST endpoints, database persistence, caching, and actuator metrics. This is a standard CRUD + orchestration service.

## Decision
Use Spring Boot with Spring Data JPA, Flyway, Caffeine cache, and Actuator.

## Consequences
- **Rapid development**: Auto-configuration, starter dependencies, embedded server
- **Production readiness**: Actuator health/metrics, profile-based configuration
- **Ecosystem**: MapStruct for DTO mapping, Flyway for schema migrations, Caffeine for caching
- **Isolation**: Spring dependencies confined to `experiment-platform` module; `protocol-core` remains Spring-free
