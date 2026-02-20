# ADR 002: Netty Over Raw NIO

## Status
Accepted

## Context
The protocol needs high-performance UDP I/O with a structured pipeline for encoding, decoding, and handling messages.

## Decision
Use Netty's event-driven pipeline model instead of raw `java.nio` DatagramChannel.

## Consequences
- **Pipeline abstraction**: Clean separation of codec, handler, and metrics concerns
- **Performance**: Netty's zero-copy ByteBuf, pooled allocators, and optimized event loops
- **Industry relevance**: Netty is widely used in production systems (gRPC, Cassandra, Elasticsearch)
- **Complexity**: Adds a framework dependency, but the pipeline model matches our protocol stages naturally
