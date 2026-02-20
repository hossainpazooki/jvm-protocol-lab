# ADR 001: Monorepo Over Polyrepo

## Status
Accepted

## Context
The project consists of a shared protocol library consumed by multiple applications (sender, receiver, experiment platform, benchmarks). We need to decide on repository structure.

## Decision
Use a single Gradle multi-module monorepo.

## Consequences
- **Atomic changes**: Protocol interface changes propagate to all consumers in one commit
- **Single CI pipeline**: All modules validated together, no cross-repo version drift
- **Dependency sharing**: `implementation(project(":protocol-core"))` instead of published Maven artifacts
- **Portfolio clarity**: One repository link demonstrates the full system
