# HW2 — Handwritten Homework 2

## Files

- `PLC_HW2.pdf` — Scanned homework assignment or student submissions for HW2.
- `PLC_HW2_ans.pdf` — Instructor answer sheet with worked solutions.

## Quick commands

```bash
open "Hand_Written_HWs/HW2/PLC_HW2.pdf"
open "Hand_Written_HWs/HW2/PLC_HW2_ans.pdf"
```

## Notes

- If you need to digitize the solutions for web publishing or for the autograder, convert the answer PDF to text and proof-read for OCR errors.
- Consider reformatting key solutions into `Descriptions/` or course slides.

## Concepts & learning goals

- Topic focus: AST construction, visitor patterns, and syntax-directed translation.
- Students should demonstrate: clean AST node definitions, correct mapping from parse-tree constructs to AST nodes, and example traversals (visitor methods) performing a translation or evaluation.
- Grader checklist:
  - Are AST node structures well-defined and documented?
  - Are visitor methods present and correct for sample nodes?
  - Does the submission include an example showing input -> AST -> output (pretty-print or simple IR)?

### Expanded explanation, examples and rubric

## Overview

HW2 builds on parsing by asking students to produce an Abstract Syntax Tree (AST) and use traversal patterns (visitor) to perform simple translations or analyses. The AST should abstract away syntactic sugar and represent the program semantics clearly.

## Key concepts

- AST design: node classes/types for expressions, statements, declarations, with fields for children and metadata (source position).
- Visitor pattern: separation of traversal logic and processing logic using a visitor interface or callbacks.
- Syntax-directed translation: using the AST and visitors to produce output such as pretty-printed code, simple IR, or evaluations for constant expressions.

## Concrete examples

- AST node example (pseudocode):

  class BinaryExpr(Expression):
  left: Expression
  op: str
  right: Expression

- Visitor example: `visitBinaryExpr(node)` recursively visits `left` and `right` and then emits `left op right`.

## Common student mistakes

- Keeping parse-tree quirks in the AST (e.g., unnecessary nodes for parentheses) instead of simplifying.
- Mixing traversal code and processing code (violates single-responsibility) — prefer visitor methods.
- Not preserving source-location metadata, which is useful for diagnostics produced later.

## Grading rubric (suggested)

- AST design and clarity: 35 points
- Visitor/traversal correctness: 30 points
- Example translation output (pretty-print or IR): 20 points
- Documentation and examples: 15 points

## Suggested testcases

1. Simple expression: input `1 + (2 * 3)` -> AST should be BinaryExpr('+', Integer(1), BinaryExpr('\*', Integer(2), Integer(3))).
2. Small function with parameters -> AST should include FunctionDecl node with parameter list.
3. Pretty-print round-trip: parse -> AST -> pretty-print -> parse the pretty-printed output (or compare to canonical formatting).

## Autograder hints

- Validate AST node types and fields rather than exact class names to allow students flexibility in naming.
- Compare canonical, serialized AST (e.g., JSON) against expected shapes for test inputs.
- For translation tasks, check equivalence of printed output (normalize whitespace) or compare behavior on small evaluation harnesses.
