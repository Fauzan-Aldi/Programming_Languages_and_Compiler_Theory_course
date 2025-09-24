# HW3 — Handwritten Homework 3

## Files

- `HW3.pdf` — Student/instructor copy of the HW3 assignment.
- `PLC_HW3_ans.pdf` — Official answer sheet for HW3.
- `PLC_HW3_CE.pdf` — (Possibly) a corrected edition or comments/errata for HW3 answers.

## What to check

- If answers differ between `PLC_HW3_ans.pdf` and `PLC_HW3_CE.pdf`, prefer the corrected edition (`PLC_HW3_CE.pdf`) for grading.
- Use `pdftotext` to extract text for archiving and searchability.

## Concepts & learning goals

- Topic focus: name analysis and symbol table construction.
- Students should demonstrate: scoping rules, symbol table insertion/lookup behavior, and detection/reporting of common name errors (undefined identifier, duplicate declarations).
- Grader checklist:
  - Are scopes represented clearly (stack or nested tables)?
  - Are errors reported with approximate source locations?
  - Is symbol information (kind, type if applicable) stored and used correctly?

### Expanded explanation, examples and rubric

## Overview

HW3 focuses on name binding: building and querying symbol tables, enforcing scoping rules, and reporting name-related errors. A robust solution provides clear scope representation and consistent lookup/definition behavior.

## Key concepts

- Symbol table data structures: nested maps, stack-based scopes, entries containing identifier, kind (variable/function), type (optional), and declaration location.
- Scope rules: lexical (static) scoping vs dynamic scoping — this course uses lexical scoping (inner scopes see outer definitions unless shadowed).
- Error detection: undefined identifiers, redefinitions in the same scope, and mismatched declarations (function vs variable).

## Concrete examples

- Symbol table state after parsing:

  Global: { f:Function, x:Var }
  Function f scope: { y:Var }

- Lookup semantics: to resolve `x` inside `f`, check `f`'s local scope, then parent, then global.

## Common student mistakes

- Treating variable declarations as global by default (not pushing/popping scopes correctly).
- Not differentiating between declarations and uses (allowing use before declaration when language forbids it).
- Failing to record and report the original declaration location for redeclaration errors.

## Grading rubric (suggested)

- Symbol table correctness and scoping: 40 points
- Error detection and reporting: 30 points
- Test examples and documentation: 20 points
- Robustness (nested scopes, shadowing): 10 points

## Suggested testcases

1. Shadowing: global `x`, then `function f(){ int x; use x; }` — resolves to inner `x`.
2. Undefined use: `use y;` where `y` has no declaration — must be reported.
3. Redeclaration: `int x; int x;` in same scope should be flagged.

## Autograder hints

- For automated checks, provide small code snippets and assert the symbol table after analysis (serialize symbol tables to JSON for comparison).
- For errors, assert that the analyzer produces a specific error kind and approximate source location (line number or token index).
