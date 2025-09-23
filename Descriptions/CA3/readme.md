# CA3 — Phase 3: Type Analysis & Vulnerability Detection

## Overview

Phase 3 adds type analysis and basic static vulnerability detection to the compiler pipeline:

- Implement `TypeEval` / `TypeChecker` to determine expression and function types
- Implement `VulnDetector` to find uninitialized variables, user-controlled allocations, and memory leaks
- Report type errors and vulnerabilities in the required formats

## Links

- Phase 3 description: [https://docs.google.com/document/d/1bbe47xOPw_rY_eOfeAAqd8rg7_jXm7ppASSr9MJVuFw](https://docs.google.com/document/d/1bbe47xOPw_rY_eOfeAAqd8rg7_jXm7ppASSr9MJVuFw)

## Prerequisites

- Completion of Phases 1 and 2 (working AST and NameAnalyzer)
- Java 11+, testing framework (JUnit recommended)

## Errors and vulnerabilities to detect

### Type errors (examples):

- `ArgumentTypeMismatch` — function call arguments don't match parameter types
- `NonSameOperands` — operands to an operator have incompatible types
- `ReturnTypeMismatch` — a function returns a value incompatible with its declared return type

### Vulnerabilities (CE students):

- `UninitializedVariable` — use of a variable before initialization
- `UserControlledMalloc` — `malloc` with user-controlled size (without validation)
- `MemoryLeak` — allocated memory not freed on all paths

## Implementation notes

- When type errors are present, collect and print all type errors (do not stop at first error).
- Each error or vulnerability should include location (line/column or line number) and a short description or error code consistent with the tests.
- Consider dataflow analysis for MemoryLeak detection (track allocation sites and free operations per function / path).

## Deliverables

- `TypeChecker` implementation (visitor) and related type classes
- `VulnDetector` implementation and vulnerability report generator
- Unit and integration tests showing detection of each error/vulnerability type

## Testing and example run

```bash
# compile
javac -cp utilities/antlr-4.13.1-complete.jar -d build/classes src/**/*.java

# run type checker and vuln detector
java -cp "utilities/antlr-4.13.1-complete.jar:build/classes" com.compiler.SimpleLang -phase3 tests/type/ArgumentMismatch-1.cpy
```

## Output formats

- Type errors: one-per-line with format including line number and error description (see sample outputs in `tests/type`)
- Vulnerabilities: one-per-line with error code/name and location (see `tests/vuln`)

## Support

For subtle behavior (e.g., interprocedural leaks), document assumptions in your code comments and README. Ask course staff for clarifications if a test behaves ambiguously.
