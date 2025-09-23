# PLC - Competition Questions (Context)

This document contains the competition / exercise problems used in the Compiler Design course (PLC). It describes each problem, required outputs, and how to run/verify solutions using an SMT solver (Z3). The README is intended to be concise and machine-friendly for students who will implement automated solvers.

## Overview

Contents:

- Sudoku (SMT encoding)
- Eight Trucks (packing optimization)
- Bounded Model Checking (program reachability)

Each problem includes: a clear statement, expected output format, and hints about how to encode the problem for automated solving (Z3).

## Prerequisites

- Java 11+ or newer (for course tools and examples)
- Z3 (recommended version: 4.14.x)
- Python 3.8+ (optional helpers)

## Installing Z3 (cross-platform)

macOS (Homebrew):

```bash
brew install z3
```

Linux (Ubuntu/Debian):

```bash
sudo apt update
sudo apt install z3
# or download from https://github.com/Z3Prover/z3/releases
```

Windows:

- Download the appropriate release from https://github.com/Z3Prover/z3/releases and follow the included instructions. If you need `libz3java` for Java bindings, place it on your PATH and/or the project directory as required by your platform.

Verify Z3 is installed:

```bash
z3 --version
```

## Problem 1 — Sudoku (SMT)

Goal: encode a Sudoku-like puzzle using SMT and find the unique solution. The variant used here has two additional symbols:

- `>` between two adjacent cells means the right cell value is greater than the left.
- `0` between two adjacent cells means the two adjacent cells are consecutive (difference of exactly 1).

Required final answer: the nine numbers of the bottom-most row concatenated (without separators).

Hints:

- Use integer variables in range 1..9 for each cell.
- Add row/column/3x3 block uniqueness constraints.
- Encode `>` as a strict inequality and `0` as `abs(x - y) == 1`.

Example Z3 (pseudo):

```smt
; declare vars
; add domain constraints
; add uniqueness constraints
; add custom > and consecutive constraints
(check-sat)
(get-model)
```

Output: print only the bottom row numbers concatenated (e.g., `123456789`).

## Problem 2 — Eight Trucks (Packing & Optimization)

Goal: maximize number of tomato packages transported subject to capacity and item constraints.

Specifications (summary):

- 8 trucks, capacity 8000 kg, max 8 packages per truck
- Item counts and weights (lower/at least bounds are specified in the original problem)
- Only 3 trucks have coolers (required for cucumbers)
- Lettuce packages cannot share the same truck

Part 1: maximize tomato packages with the constraints above.
Part 2: add constraint that tomatoes and carrots cannot be placed in the same truck.

Hints:

- Model with integer decision variables for counts per truck and boolean indicators for cooler-equipped trucks.
- Use `maximize` in Z3 Optimize or perform a search loop if Optimize is not available.

Output: a single integer — the maximum number of tomato packages deliverable under the given constraints.

## Problem 3 — Bounded Model Checking (Small Program Reachability)

Goal: determine which values of `n` in [1..10] cause the given nondeterministic program to reach `crash`.

Program (conceptual):

```c
int x = 0;
int y = 0;
for (int i = 0; i < n; i++) {
  if (?) {
    x = x + 1;
    y = y + 2;
  } else {
    x = x + 2;
    y = y + 1;
  }
}
if (x == y) { crash; }
```

Interpretation: the `?` indicates a nondeterministic choice (both branches possible). For each `n` in 1..10, check whether there exists a sequence of branch choices that leads to `x == y` after the loop.

Required output: concatenate all such `n` values (in increasing order) to form a single number. Example: if `n` values are 2,4,8, output `248`.

Hints:

- Model branch choices as boolean variables per iteration and solve for existence of a satisfying assignment.
- Alternatively unroll the loop and use linear arithmetic constraints to check reachability per `n`.

## Submitting and Verifying

- Each problem's output is a short string or integer. Follow the exact output format; autograders are strict.
- Include a short `solver.py` (or `solver.smt2`) in your submission demonstrating the encoding and printing the requested output.

## References & Resources

- Z3: https://github.com/Z3Prover/z3
- SMT-LIB standard: https://smtlib.cs.uiowa.edu/

---

If you need help converting a constraint into SMT or running Z3 on your system, open an issue in the course repository or ask the TA via the course channels.
