# HW4 — Handwritten Homework 4

## Files

- `HW4.pdf` — HW4 assignment or scanned student submissions.
- `PLC_HW4.pdf` — Instructor copy or official statement of the problems.
- `Compiler_HW4_ans.pdf` — Instructor answer/solutions for HW4.

## Viewing and extraction

```bash
open "Hand_Written_HWs/HW4/HW4.pdf"
open "Hand_Written_HWs/HW4/PLC_HW4.pdf"
open "Hand_Written_HWs/HW4/Compiler_HW4_ans.pdf"
```

## Suggested next steps

- Convert important answer derivations into typed notes for the lecture slides.
- If you want to make these available as practice problems, remove student-identifiable information and reformat into a PDF with typed solutions.

## Concepts & learning goals

    - Are type rules and checks present and justified?
    - Are type errors correctly identified and explained?
    - If code emission is present, does the emitted code correctly implement the high-level construct shown?

### Expanded explanation, examples and rubric

## Overview

HW4 focuses on static type checking and a small code emission stage. Students implement type inference/checking rules for expressions, assignments, and calls, and optionally emit a simple three-address or stack-based code for well-typed programs.

## Key concepts

- Typing judgments: expressions have types (int, bool, pointer, etc.); assignments require compatibility; function calls check argument types against parameter types.
- Type errors: mismatched operand types (e.g., adding int to pointer without cast), wrong number/types of function arguments, returning a value of the wrong type.
- Minimal code emission: translate AST to simple instructions preserving evaluation order; only emit code for well-typed programs.

## Concrete examples

- Expression typing:

  - `1 + 2` : int
  - `x && y` : bool (requires both `x` and `y` be bool)

- Function calls:

  - `f(int,int)` called with `(1,true)` should be a type error (2nd arg mismatch).

## Common student mistakes

- Allowing implicit conversions not defined by the language (e.g., bool <-> int).
- Forgetting to check argument counts on function calls.
- Emitting code for ill-typed ASTs (should refuse or halt with error).

## Grading rubric (suggested)

- Type system completeness and correctness: 45 points
- Error detection and helpful messages: 25 points
- Code emission for well-typed programs: 20 points
- Tests and documentation: 10 points

## Suggested testcases

1. Arithmetic: `(1 + (2 * 3))` — type int; emits correct instruction sequence.
2. Boolean error: `1 && 0` — should error (operands not bool).
3. Function arg mismatch: `call f(1,2)` when `f` expects `(int,bool)` — error.

## Autograder hints

- Provide well-typed and ill-typed sample programs and assert that well-typed programs produce no errors and a specific code emission shape (e.g., a small instruction list), while ill-typed programs produce specific error categories.
- For partial credit, allow tests that assert specific parts of the type checking pipeline (e.g., expression typing only).
