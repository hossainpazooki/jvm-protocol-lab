# JVM Protocol Lab

A reliable UDP file-transfer protocol with pluggable congestion control (Reno, Veno, Cubic), built on Netty pipelines. Includes a Spring Boot experiment platform, JMH benchmarks, and a React dashboard for visualizing algorithm behavior under different network conditions.

## Architecture

```
protocol-core          Sealed message types, Netty codec, pipeline handlers,
                       congestion strategies, RTT estimator
    |
    +--- sender        CLI that chunks a file and transmits over UDP
    +--- receiver      CLI that reassembles chunks with selective ACK
    +--- experiment-platform
    |        Spring Boot REST API + PostgreSQL for running
    |        controlled experiments and recording metrics
    +--- experiment-cli
    |        Picocli client for the experiment API
    +--- benchmarks    JMH microbenchmarks (codec throughput, algorithm comparison)
    +--- integration-tests
             End-to-end transfer, loss recovery, API tests (TestContainers)

dashboard/             React + Recharts + Tailwind frontend
```

## Protocol

Eight message types modeled as Java 21 sealed records:

```
Sender                         Receiver
  |  INIT -----------------------> |
  |  <----------------- INIT_ACK  |
  |  DATA [window] --------------> |
  |  ACK_BITMAP_REQUEST ----------> |
  |  <-------- ACK_BITMAP_RESPONSE |
  |  DATA [retransmit missing] --> |
  |  <---------- ALL_BUT_LAST_ACK |
  |  FINAL_DATA ------------------> |
  |  <-------- TRANSFER_COMPLETE  |
```

## Congestion Strategies

| Strategy | Approach | Loss Response |
|----------|----------|---------------|
| **Reno** | AIMD &mdash; exponential slow start, linear congestion avoidance | `ssthresh = cwnd/2`, `cwnd = ssthresh` |
| **Veno** | Estimates backlogged packets to distinguish random vs congestion loss | Random: `cwnd * 4/5`; Congestion: Reno halving |
| **Cubic** | Cubic function for window growth, better on high-BDP networks | `cwnd * 0.7`, cubic recovery curve |

## Prerequisites

- Java 21
- Docker & Docker Compose (for PostgreSQL, Prometheus, Grafana)
- Node.js 18+ (for the dashboard)

## Quick Start

```bash
# Start infrastructure
docker compose up -d

# Build all modules
./gradlew build

# Run the receiver
./gradlew :receiver:run --args="-p 9000 -o received.bin"

# Send a file with Veno congestion control
./gradlew :sender:run --args="-t localhost:9000 -f myfile.bin -a veno"

# Start the experiment platform
./gradlew :experiment-platform:bootRun

# Run an experiment via CLI
./gradlew :experiment-cli:run --args="-a cubic -l 0.05 -r 5"

# Launch the dashboard
cd dashboard && npm install && npm run dev
```

## API Endpoints

| Method | Path | Description |
|--------|------|-------------|
| `POST` | `/api/experiments` | Create and run an experiment |
| `GET`  | `/api/experiments` | List all experiments |
| `GET`  | `/api/experiments/{id}` | Get experiment by ID |
| `GET`  | `/api/experiments/compare?algorithms=reno,veno&lossRate=0.05` | Compare algorithms |

## Running Tests

```bash
# Unit tests
./gradlew test

# Integration tests (requires Docker for TestContainers)
./gradlew :integration-tests:test

# JMH benchmarks
./gradlew :benchmarks:jmh
```

## Configuration

Default protocol settings in `application.conf`:

```
protocol {
  chunk-size = 1400
  max-retransmissions = 10
  initial-window-size = 1
  receiver-buffer-size = 65536
  session-timeout = 30s
}
```

## Tech Stack

**Core:** Java 21, Netty 4.1, Guice 7, Typesafe Config, Micrometer, Picocli
**Platform:** Spring Boot 3.4, PostgreSQL, Flyway, Caffeine, MapStruct
**Frontend:** React 19, Recharts, Tailwind CSS, Vite
**Testing:** JUnit 5, Mockito, TestContainers, JMH
**DevOps:** Gradle (Kotlin DSL), Jib, GitHub Actions, Docker Compose, Prometheus, Grafana

## CI/CD

Three GitHub Actions workflows:

- **CI** &mdash; builds all modules, runs unit and integration tests on every push/PR
- **Container Build** &mdash; builds Docker images via Jib for sender, receiver, and experiment-platform on pushes to `main`
- **Benchmarks** &mdash; runs JMH benchmarks weekly (Monday 6 AM UTC) with results uploaded as artifacts

## Architecture Decision Records

| ADR | Decision |
|-----|----------|
| [001](docs/adr/001-monorepo-over-polyrepo.md) | Monorepo over polyrepo |
| [002](docs/adr/002-netty-over-raw-nio.md) | Netty over raw NIO |
| [003](docs/adr/003-sealed-types-for-protocol.md) | Sealed types for protocol messages |
| [004](docs/adr/004-wheel-timer-for-rto.md) | Hashed wheel timer for RTO |
| [005](docs/adr/005-spring-boot-for-experiment-api.md) | Spring Boot for experiment API |
