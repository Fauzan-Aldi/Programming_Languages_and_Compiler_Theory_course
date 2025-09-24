# Hand_Written_HWs

This folder contains scanned / exported PDFs of handwritten homeworks and their answer sheets for the course. The files are grouped by homework (HW1..HW4). These READMEs explain what each PDF contains, how to open or extract the content on macOS/Linux, and suggested next steps for instructors or students who want to convert, grade, or re-use the material.

## Structure

- `HW1/`
- `HW2/`
- `HW3/`
- `HW4/`

Each subfolder contains one or more PDF files. See the per-homework README in each subfolder for file-level details.

## Quick actions (macOS)

- Open a PDF in Preview: `open "HW1/PLC_HW1.pdf"`
- Open an answers PDF: `open "HW1/PLC_WH1_ans.pdf"`

## Extract text (optional)

If you want text copies or plain-text answers, use `pdftotext` (from `poppler`) or `pdfminer`. Example using `pdftotext`:

```bash
pdftotext "Hand_Written_HWs/HW1/PLC_HW1.pdf" HW1_text.txt
```

Or using Python and `pdfplumber`:

```bash
pip install pdfplumber
python - <<PY
import pdfplumber
with pdfplumber.open('Hand_Written_HWs/HW1/PLC_HW1.pdf') as pdf:
    text = '\n'.join(p.extract_text() or '' for p in pdf.pages)
    print(text[:1000])
PY
```

## License / Attribution

These are course materials and student-submitted homework scans. Do not redistribute or publish student answers without permission. Use them for study, grading, or converting to instructor materials only.

## Contact / Maintainer

If files are missing, corrupted, or you want high-resolution scans, contact the course maintainer listed in the top-level repository README.

## Concepts covered by the homeworks

Below is a brief, focused explanation of the core concepts each handwritten homework (HW1..HW4) is intended to teach. Use these notes when reading the student submissions or the instructor answer sheets to know what to expect in the solutions and what to look for when grading.

### HW1 — Fundamentals: Lexical structure & simple parsing

- Core concepts: tokenization (lexing), regular expressions for token sets, handling comments/whitespace, and building a simple parser for arithmetic expressions or statements (often recursive descent or using parser generators).
- Learning objectives:
  - Understand how input characters are grouped into tokens and how lexer rules are prioritized.
  - Implement/recognize grammar rules for expressions, precedence, and associativity.
  - Extract meaningful error messages for malformed tokens or unexpected input.
- What to look for in answers:
  - Correct token definitions and examples (identifiers, numbers, operators).
  - Proper handling of precedence and associativity in parsing examples.
  - Clear error cases and boundary tests (empty input, unterminated string/comment).

### HW1 — Expanded explanation, examples and rubric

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

## Typical student mistakes

- Not enforcing longest-match: e.g., splitting `==` into two `=` tokens.
- Incorrect precedence: parsing `1+2*3` as `(1+2)*3` instead of `1+(2*3)`.
- Failing to handle escape sequences in strings, or not detecting unterminated strings.
- Not tracking source location (line/column) in tokens — this is important for meaningful error messages.

## Grading rubric (suggested)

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

### HW2 — Syntax-directed translation & AST construction

- Core concepts: parse-tree → abstract syntax tree (AST) construction, tree traversal patterns (visitor), and simple syntax-directed translation (e.g., building a symbol or type annotation stub).
- Learning objectives:
  - Map parse-tree nodes to cleaner AST node types that represent program structure.
  - Use a visitor pattern to traverse and perform transformations on the AST.
  - Implement basic translation rules (e.g., expression evaluation, pretty-printing, or simple IR emission).
- What to look for in answers:
  - Well-structured AST class definitions with fields for children and source-location metadata.
  - Example traversal code (visitor methods) that demonstrates node processing order and correct payload extraction.
  - Small translation examples showing input → AST → output (pretty-printed code or simple IR).

### HW2 — Expanded explanation, examples and rubric

## Overview

HW2 builds on parsing by asking students to produce an Abstract Syntax Tree (AST) and use traversal patterns (visitor) to perform simple translations or analyses. The AST should abstract away syntactic sugar and represent the program semantics clearly.

## Key concepts

- AST design: node classes/types for expressions, statements, declarations, with fields for children and metadata (source position).
- Visitor pattern: separation of traversal logic and processing logic using a visitor interface or callbacks.
- Syntax-directed translation: using the AST and visitors to produce output such as pretty-printed code, simple IR, or evaluations for constant expressions.

## Concrete examples

- AST node example (pseudocode):

```text
class BinaryExpr(Expression):
    left: Expression
    op: str
    right: Expression
```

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

### HW3 — Name analysis and semantic checks

- Core concepts: symbol tables, scoping rules (global vs local), declaration vs use, and basic semantic checks (redeclared identifiers, undefined variables, simple kind/type checks).
- Learning objectives:
  - Implement nested symbol tables or scope stacks to handle block/function scopes.
  - Detect and report common name-related errors (undefined identifier, duplicate declaration, wrong arity for calls if applicable).
  - Produce meaningful error messages with source locations.
- What to look for in answers:
  - Symbol table data structures (maps/dictionaries keyed by identifier) and clear scope-enter/exit logic.
  - Unit-style examples: given code snippet → symbol table contents after analysis.
  - Error reporting examples with the correct line/column information.

### HW3 — Expanded explanation, examples and rubric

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

### HW4 — Type analysis, semantic checking and small code generation tasks

- Core concepts: static type systems, type checking algorithms, subtyping or compatibility rules (if applicable), and simple code emission or translation to an intermediate representation.
- Learning objectives:
  - Implement a type-checker that traverses the AST and infers/checks types for expressions and statements.
  - Enforce constraints like return-type matching, operator-operand compatibility, and correct function call signatures.
  - (Optionally) Emit a small target (three-address code, stack-based bytecode, or simple assembly) for a subset of the language.
- What to look for in answers:
  - Type rules expressed clearly (e.g., inference rules or code) and how errors are handled.
  - Example derivations showing why a given expression has a certain type or why a type error is reported.
  - If code generation is included: a small example mapping a high-level construct to the emitted code with comments.

### HW4 — Expanded explanation, examples and rubric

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

## How these concepts map to the scanned PDFs

- Instructor answer PDFs (`*_ans.pdf` or `_CE.pdf`) typically contain worked derivations, symbol table snapshots, and explanation comments. Use them as a gold standard when grading.
- Student PDFs may contain partial solutions or alternate valid approaches — focus on correctness of reasoning, not only on exact formatting.
- For OCR/text extraction: handwritten derivations are often low-quality for OCR; prefer manual review when verifying symbolic derivations or type judgments.

If you want, I can append short canonical-check templates (one-page checklists) into each HW subfolder — e.g., `HW1/checklist.md` with 6 items graders should verify for HW1 — and/or generate a one-page summary PDF per HW that collects the key answer snippets from the instructor PDF.
