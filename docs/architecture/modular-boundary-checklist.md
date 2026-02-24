# Modular Boundary Checklist

Use this checklist for every PR to protect modular-monolith boundaries.

## Allowed Dependency Direction

`api -> application -> domain`  
`infrastructure -> application/domain` (implements ports)

Do not allow:

- `domain -> infrastructure`
- `domain -> api`
- cross-module direct access to another module's `infrastructure`

## PR Review Checklist

1. Module ownership is clear
- Does this change belong to exactly one owning module?
- If shared behavior is introduced, is ownership still explicit?

2. No cross-module repository/entity reach-through
- No imports from another module's `infrastructure` package.
- No direct mutation of another module's domain entities.

3. API layer is thin
- Controllers contain no business rules.
- Controllers delegate to application use-cases.
- Response/request DTOs are used instead of exposing persistence entities directly.

4. Application layer contains business orchestration
- Use-cases coordinate rules and transactions.
- External dependencies are called through interfaces/ports.

5. Domain remains framework-light
- Domain classes do not depend on web/controller concerns.
- Invariants are enforced in domain behavior (not only in controllers).

6. Infrastructure is replaceable
- DB/external client logic is isolated in `infrastructure`.
- Infra classes implement interfaces expected by application/domain.

7. No circular dependencies
- Module A should not require Module B if Module B already requires Module A.
- Imports and wiring should stay acyclic.

8. Data ownership is respected
- One module is responsible for write operations of each aggregate.
- Other modules only consume via APIs/application contracts.

9. Testing is module-oriented
- Core business logic has unit tests in module scope.
- Integration tests cover module boundaries and API contracts.

10. `common` is not a business dump
- `common` contains technical cross-cutting concerns only.
- Business/domain logic must remain in owning module.

## Smell Signals (Stop and Refactor)

- A single service has dependencies from many unrelated modules.
- A small change forces edits in multiple modules.
- Feature implementation requires importing internal classes from another module.
- Tests require full application context for simple module behavior.

## Minimal PR Template Section

Copy this into PR descriptions:

```text
### Modular Boundary Check
- [ ] Owning module identified:
- [ ] No cross-module infrastructure imports
- [ ] Controllers are thin and use application services
- [ ] Domain invariants updated (if needed)
- [ ] No circular dependency introduced
- [ ] Tests added/updated for boundary behavior
```
