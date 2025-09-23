# Template: Test Conditions

This directory is a template for organizing test-condition related projects and exercises used in the PLC course.

## Purpose

Provide a minimal, consistent structure for test-condition exercises (e.g., SMT/optimization problems, small puzzles, or verification tasks).

## Recommended Structure

- `README.md` (this file)
- `problem.md` — human-readable problem statement
- `solutions/` — solver implementations and helper scripts
- `tests/` — sample inputs and expected outputs
- `.idea/` or project files (ignored by VCS if not needed)

## How to use

1. Copy this folder to create a new exercise.
2. Fill `problem.md` with the full statement and constraints.
3. Add solver implementations under `solutions/` (Python, SMT-LIB, etc.).
4. Add `tests/` with example testcases and expected outputs for quick verification.

## Example

- `problem.md`: describes the Eight Trucks problem or Sudoku variant.
- `solutions/solver.smt2`: Z3 encoding with `check-sat` and `get-model`.
- `tests/expected.txt`: expected string output for autograder.

## Notes

Keep the problem statement precise and include exact output format required by grading scripts. Use consistent filenames to allow automated test harnesses to find solutions.
