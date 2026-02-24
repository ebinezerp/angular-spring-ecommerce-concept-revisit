# Ecommerce Codex

Learning-first ecommerce application built from scratch to revisit core concepts and learn latest updates in Angular, Bootstrap, and Spring Boot.

## Goal

- Build a production-style ecommerce app as a solo developer.
- Learn by implementing end-to-end features hands-on.
- Keep architecture clean and modular while increasing complexity gradually.

## Tech Stack

- Frontend: Angular 21
- UI Framework: Bootstrap 5.3.x
- Backend: Spring Boot
- Database: PostgreSQL (planned)
- Cache: Redis (planned)

## Repository Structure

```text
ecommerce-codex/
  apps/
    web-angular/
    api-spring/
  docs/
    architecture/
    adr/
    dev-log/
  infra/
    docker-compose.yml
  README.md
```

## Day 1 Scope

- Initialize repository structure.
- Add project documentation baseline.
- Scaffold Angular project under `apps/web-angular`.
- Scaffold Spring Boot project under `apps/api-spring`.
- Initialize git and push first commits.

## Getting Started

### 1) Frontend (Angular)

```bash
cd apps
ng new web-angular --routing --style=scss
cd web-angular
ng serve
```

### 2) Backend (Spring Boot)

Create app from start.spring.io (or IDE) with:

- Spring Web
- Spring Data JPA
- Validation
- Spring Security
- PostgreSQL Driver
- Flyway Migration
- Actuator

Place generated project at:

```text
apps/api-spring
```

Run backend:

```bash
cd apps/api-spring
./mvnw spring-boot:run
```

## Documentation Plan

- Architecture notes: `docs/architecture/`
- Modular boundary checklist: `docs/architecture/modular-boundary-checklist.md`
- Decisions (ADR): `docs/adr/`
- Daily progress log: `docs/dev-log/day-01.md`

## Architecture Guardrails

- We are using package-level modular monolith boundaries inside the Spring Boot app.
- PRs should follow `docs/architecture/modular-boundary-checklist.md`.
- Later improvement (planned): add automated Spring Modulith verification tests to enforce module boundaries in CI.

## Roadmap (High Level)

1. Foundation and tooling
2. Auth and security
3. Catalog and search
4. Cart and checkout
5. Orders and payments
6. Inventory and promotions
7. Admin and reporting
8. Testing, observability, and hardening

## Git Workflow

- Small, focused commits.
- Conventional commit style (`chore`, `feat`, `fix`, `docs`, `test`, `refactor`).
- Main branch protected; use feature branches for implementation.

## Next Immediate Steps

1. Create `apps/web-angular`.
2. Create `apps/api-spring`.
3. Add `docs/dev-log/day-01.md` with what was completed.
4. Commit and push.
