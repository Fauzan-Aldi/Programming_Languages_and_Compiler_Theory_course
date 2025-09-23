# CA2 — Phase 2: Name Analysis & Optimization

## Overview

Phase 2 builds on the AST and implements name analysis (symbol table) and basic code optimizations:

- Implement `NameAnalyzer` to populate and validate symbol tables and scopes
- Implement optimization passes (dead code elimination, unreachable code removal, parameter pruning, etc.)
- Produce CPY output (the simplified, indentation-based language) after optimizations

## Links

- Phase 2 description: [https://docs.google.com/document/d/13wGny0o6JbuuqhLIDN8PAY5SeDVgEpiIEkZ8cidPgr4](https://docs.google.com/document/d/13wGny0o6JbuuqhLIDN8PAY5SeDVgEpiIEkZ8cidPgr4)

## Prerequisites

- Completion of Phase 1 (AST and parsing)
- Java 11+, ANTLR runtime available

## Assumptions and test rules

- When name-analysis errors are present, print only the errors (one-per-line) and do not run optimizations.
- Function calls are checked for existence and argument count only (no type checking at this phase).
- Built-in functions such as `printf`/`scanf` should not be reported as missing.

## Main tasks

1. Symbol table design
   - Support nested scopes: global, function, block
   - Support symbol lookup with shadowing rules
2. Implement `NameAnalyzer` visitor
   - Populate symbol table entries for functions, variables, and parameters
   - Report errors like `Line:<LineNumber>-> <Name> not declared`
3. Implement optimizer(s)
   - Remove unreachable code after `return`
   - Remove unused variables/parameters (for CE students)
   - Remove ineffective statements (no side-effects)
   - Substitute `typedef` and constants where applicable
   - Reachability analysis from `main` (drop dead functions)
4. Produce final output in CPY format (indentation-based)

## Deliverables

- `NameAnalyzer` implementation and symbol table classes
- `Optimizer` visitor(s) and any helper passes
- Final `CPY` output generator
- Tests demonstrating optimization correctness

## Testing and expected outputs

- Provide test `.c` files and their expected optimized `cpy` outputs
- When errors are detected, produce the exact error messages used by the autograder

## Example error format

```
Line:12-> myVar not declared
Line:20-> someFunc not declared
```

## Example run (command-line)

```bash
# compile
javac -cp utilities/antlr-4.13.1-complete.jar -d build/classes src/**/*.java

# run the analyzer/optimizer
java -cp "utilities/antlr-4.13.1-complete.jar:build/classes" com.compiler.SimpleLang -phase2 input.cpy > output.cpy
```

## Support

If you run into ambiguous test behavior, review the sample tests included in `tests/` and consult the course staff.
