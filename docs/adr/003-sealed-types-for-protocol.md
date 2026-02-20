# ADR 003: Sealed Types for Protocol Messages

## Status
Accepted

## Context
The protocol has a fixed set of 8 message types. We need compile-time exhaustiveness checking when pattern-matching on message types.

## Decision
Use Java 21 sealed interfaces and records for the message hierarchy.

## Consequences
- **Exhaustiveness**: `switch` expressions over `ProtocolMessage` must handle all 8 types
- **Immutability**: Records are inherently immutable, preventing accidental mutation of in-flight messages
- **Compact syntax**: Record declarations eliminate boilerplate (constructors, getters, equals, hashCode)
- **Wire format alignment**: Record fields map directly to protocol wire fields
