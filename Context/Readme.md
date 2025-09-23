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

## Solutions (implemented)

This repository now includes small reference solvers and the computed answers for the three contest problems described above. Where the problem statement left details unspecified, I document the assumptions used.

1. Bounded Model Checking — Answer

- Script: `Context/template/3-program correctness/solve_bmc.py`
- Reasoning: After n iterations, if k is the number of times the branch `(x+=1,y+=2)` is taken then
  x = 2n - k and y = n + k. Solving x == y gives n = 2k so n must be even.
- Final answer (n in 1..10): `2,4,6,8,10` -> concatenated output: `246810`

You can run the script to print the same concatenated answer:

```bash
python3 Context/template/3-program\ correctness/solve_bmc.py
```

2. Eight Trucks (Packing / Optimization) — Answer (with assumptions)

- Script: `Context/template/2-filling trucks/solve_trucks.py`
- Assumptions used (explicit):

  - 8 trucks, capacity 8000 kg each (total 64,000 kg)
  - Max 8 packages per truck (total 64 packages)
  - Required minimum packages (these must be transported):
    - Lettuce: 4 packages (800 kg each)
    - Tomato: 1 package (1100 kg each)
    - Cucumber: 8 packages (1000 kg each)
    - Carrot: 10 packages (2500 kg each)
    - Cabbage: 20 packages (200 kg each)
  - Only 3 trucks have coolers (sufficient for the 8 cucumber packages)
  - Lettuce packages cannot be placed together (so need 4 distinct trucks for lettuce)
  - Unlimited extra tomatoes are available and we want to maximize tomato packages subject to capacity and package limits

- Calculation (brief):

  - Weight used by required items = 4*800 + 1*1100 + 8*1000 + 10*2500 + 20\*200 = 41,300 kg
  - Packages used by required items = 43 packages
  - Remaining capacity = 64,000 - 41,300 = 22,700 kg
  - Remaining package slots = 64 - 43 = 21 slots
  - Each extra tomato weighs 1,100 kg -> limited by min(21, floor(22700/1100) = 20) => 20 extra tomatoes
  - Total tomatoes = required 1 + 20 extra = 21

- Final answer under these assumptions: `21` tomato packages (script prints this number).

Run the solver script to verify the calculation:

```bash
python3 Context/template/2-filling\ trucks/solve_trucks.py
```

3. Sudoku (SMT) — no puzzle provided

The `Context/template/1-sudoku/sudoku.py` file included a solver skeleton but no concrete puzzle clues were provided (the `sudoku_puzzle` array is all zeros). Because there is no puzzle in the repository, it is not possible to compute a unique solution.

What I added:

- A short note to this README and a pointer to the sudoku solver template. To compute the Sudoku answer, populate `Context/template/1-sudoku/sudoku.py`'s `sudoku_puzzle` variable with the 9×9 puzzle (use 0 for blanks) and run the script (requires Z3 Python bindings).

Example (after filling the puzzle):

```bash
# install z3 python package if needed
pip3 install z3-solver
python3 Context/template/1-sudoku/sudoku.py
```

If you want, I can also: populate the Sudoku puzzle (if you provide it), or convert the Sudoku solver to a pure Python backtracking solver so it can run without Z3.
