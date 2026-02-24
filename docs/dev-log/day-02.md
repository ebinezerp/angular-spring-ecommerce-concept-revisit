# Day 02 - Catalog Domain and Modular Monolith Foundations

Date: 2026-02-22

## What We Completed

1. Clarified architecture direction:
- Decided to continue with a single Spring Boot module and enforce boundaries by package structure.
- Deferred Maven multi-module split for later when boundary pressure appears.

2. Expanded catalog domain model:
- Reworked initial placeholder domain classes.
- Added richer domain objects:
  - `Category`
  - `Product`
  - `ProductVariant`
  - `VariantOption`
  - `ProductImage`
  - `ProductAttribute`
- Added enums:
  - `ProductStatus`
  - `VariantStatus`
  - `CurrencyCode`

3. Updated backend dependencies:
- Added:
  - `spring-boot-starter-data-jpa`
  - `spring-boot-starter-validation`
  - `postgresql` (runtime)
- Verified build with Maven compile.

4. Defined application layer contracts for catalog reads:
- Added query use-case contract and service.
- Added query DTOs for product/category read flows.
- Added repository interfaces for query ports.

5. Refactored application package structure:
- Split `catalog/application` into:
  - `application/dto`
  - `application/port`
  - `application/usecase`
- Renamed ambiguous types:
  - `*View` -> `*Dto`
  - `*ReadPort` -> `*QueryRepository`
  - `*Criteria` -> `*Query`
- Verified compile after refactor.

6. Added architecture governance docs:
- Created modular boundary checklist:
  - `docs/architecture/modular-boundary-checklist.md`
- Added README note to use checklist in PRs and later add Modulith automated checks.

## Why We Did It This Way

1. Domain-first before API details:
- We modeled catalog business concepts first so later API and DB decisions map to real domain behavior.

2. Single module first, boundaries by convention:
- Fastest path for learning and delivery.
- Still supports modular-monolith thinking through strict package responsibilities.

3. Clear naming to reduce cognitive load:
- Names like `ProductQueryRepository` and `ProductSummaryDto` are easier to reason about than `Port/View` wording at this stage.

4. Future-safe structure:
- Current package structure can later be split into Maven multi-modules with minimal redesign.

## Thought Process Used Today

1. Started from business language:
- Clarified difference between product model vs variant.
- Clarified catalog vs inventory responsibilities.

2. Chose bounded ownership:
- Catalog owns product metadata and variant definitions.
- Inventory concerns (stock math, reservation) are intentionally separate for later.

3. Applied layering rules:
- `api -> application -> domain`
- `infrastructure` implements application contracts.

4. Reduced ambiguity with naming:
- Replaced overloaded terms (`View`, `Port`) with task-oriented names (`Dto`, `QueryRepository`).

## Questions Resolved

1. Should each module have its own `pom.xml` now?
- No. Not required for modular monolith. One `pom.xml` is valid at this stage.

2. Where should controllers live?
- In `api`, not `application` or `infrastructure`.

3. Are variants same as product model?
- No. Product is the model-level entity; variant is the sellable option combination (SKU-level).

## Risks / Gaps

1. Catalog infrastructure adapters and controllers are not completed yet.
2. DB migrations and seed data are not created yet.
3. Naming/package rules are documented but not yet automatically enforced by tests.

## Next Steps (Day 03)

1. Implement catalog query infrastructure adapters:
- `JpaCategoryQueryRepository`
- `JpaProductQueryRepository`

2. Add catalog API endpoints:
- `GET /api/v1/categories`
- `GET /api/v1/products`
- `GET /api/v1/products/{slug}`

3. Add initial DB migration + seed data for categories/products/variants.

4. Add a small integration test for product listing endpoint.
