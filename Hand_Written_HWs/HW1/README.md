# HW1 — Handwritten Homework 1

## Files

- `PLC_HW1.pdf` — The original homework assignment scanned/exported as PDF (student submission or instructor copy).
- `PLC_WH1_ans.pdf` — Instructor/answer sheet for HW1. Contains worked solutions and short grading notes.

## How to view

On macOS double-click any file to open in Preview. From the terminal:

```bash
open "Hand_Written_HWs/HW1/PLC_HW1.pdf"
open "Hand_Written_HWs/HW1/PLC_WH1_ans.pdf"
```

## How to extract text (optional)

Install `poppler` and use `pdftotext` (macOS Homebrew):

```bash
brew install poppler
pdftotext "Hand_Written_HWs/HW1/PLC_HW1.pdf" HW1_assignment.txt
pdftotext "Hand_Written_HWs/HW1/PLC_WH1_ans.pdf" HW1_answers.txt
```

## Suggested uses

- Include the instructor answer PDF in course slides when explaining solutions.
- Convert answers into typed markdown or Jupyter notebooks for automated grading examples.

## Notes for instructors

- Check `PLC_WH1_ans.pdf` for any grading rubrics or markups. If you plan to re-run this HW as an exercise, consider creating a machine-readable version of the answers to enable automated checking.

## Concepts & learning goals

- Topic focus: lexical analysis and basic parsing.
- Students should demonstrate: correct token definitions, handling of whitespace/comments, a parser (or parse examples) that respects operator precedence and associativity.
- Grader checklist:
  - Are token examples correct (identifiers, literals, operators)?
  - Does the parser handle precedence correctly in provided examples?
  - Are error cases (unterminated strings, bad tokens) explained or handled?

### Expanded explanation, examples and rubric

## Overview

HW1 focuses on the front-end building blocks: converting raw source characters into a sequence of tokens (lexing) and turning tokens into a syntactic structure (parsing). A correct solution demonstrates robust token definitions, deterministic tokenization (longest-match / lexer rule priority), and a parser that enforces operator precedence and produces a clear parse (or parse sketch).

## Key concepts

- Token definitions (regular expressions): identifiers, integer and floating literals, string literals, operators, punctuation.
- Longest-match rule and lexer priority: when two rules match the same prefix (e.g., `==` vs `=`), the lexer must choose the longest match or the higher-priority rule depending on the generator.
- Handling whitespace and comments: lexer should ignore them or produce appropriate tokens for position tracking.
- Parser strategies: recursive-descent (hand-written), LL(k), LR(1), precedence climbing / Pratt parser. The homework usually expects a small recursive-descent parser or annotated grammar.

## Concrete examples

- Identifier regex (example): `[A-Za-z_][A-Za-z0-9_]*`.
- Integer literal: `[0-9]+` (note: consider leading zeros, limits).
- String literal: `"(\\.|[^\\"])*"` (must handle escapes).
- Operator precedence (example): `*` and `/` bind tighter than `+` and `-`.

Sample grammar (expression fragment):

expr -> term (('+' | '-') term)_
term -> factor (('_' | '/') factor)\*
factor -> NUMBER | IDENT | '(' expr ')'

## Typical student mistakes

- Not enforcing longest-match: e.g., splitting `==` into two `=` tokens.
- Incorrect precedence: parsing `1+2*3` as `(1+2)*3` instead of `1+(2*3)`.
- Failing to handle escape sequences in strings, or not detecting unterminated strings.
- Not tracking source location (line/column) in tokens — this is important for meaningful error messages.

## Grading rubric (suggested, out of 100)

- Token definitions and correctness: 30 points
- Lexer behavior & edge cases (whitespace, comments, longest-match): 20 points
- Parser correctness for precedence/associativity: 30 points
- Error handling and messages (unterminated tokens, invalid characters): 10 points
- Documentation / examples in submission: 10 points

## Suggested testcases (for graders / autograder)

1. Simple arithmetic: `1+2*3` -> parser must build tree corresponding to `1 + (2*3)`.
2. Edge tokenization: `a==b` vs `a=b` (ensure `==` recognized).
3. Unterminated string: `"hello` -> should report an unterminated-string error with position.

## Autograder hints

- Unit-test the lexer by asserting a given input string yields a specific token sequence (token types and lexemes).
- Unit-test the parser by asserting that the parse tree for an expression has the expected shape (e.g., root operator and child operators).
- Use small sample files and compare printed AST/preorder traversal to expected output.
