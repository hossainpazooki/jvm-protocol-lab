# ADR 004: Hashed Wheel Timer for RTO

## Status
Accepted

## Context
Retransmission timeouts (RTO) need to be managed for potentially thousands of in-flight packets. Using `ScheduledExecutorService` creates one future per packet.

## Decision
Use Netty's `HashedWheelTimer` for efficient timeout management.

## Consequences
- **O(1) timer operations**: Start/cancel timeouts are constant-time regardless of concurrent timers
- **Low memory overhead**: Single wheel structure vs. one `ScheduledFuture` per packet
- **Tick granularity trade-off**: 100ms tick resolution is acceptable for our RTO range (200ms - 60s)
- **Netty integration**: Natural fit since we already use Netty for I/O
