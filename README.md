# SimpleLang Compiler

## Overview

This project implements a compiler for the **SimpleLang** programming language as part of the Programming Language Concepts (PLC) course. This is Phase 2, focusing on advanced type analysis, semantic checking, and vulnerability detection.

SimpleLang is a C-like programming language designed for educational purposes to demonstrate compiler construction techniques, particularly type checking and static analysis.

## Features

- **Lexical & Syntax Analysis**: Tokenization and parsing using ANTLR
- **Abstract Syntax Tree (AST)**: Complete AST representation with visitor pattern
- **Symbol Table Management**: Scope-aware symbol table with type information
- **Type Analysis**: Comprehensive static type checking including:
  - Type compatibility for expressions and assignments
  - Function return type verification
  - Argument type matching
  - List and array type checking
- **Semantic Error Detection**: Detection of various semantic errors
- **Vulnerability Detection**: Static analysis for common security vulnerabilities:
  - Uninitialized variables
  - Memory leaks (undeallocated pointers)
  - User-controlled memory allocation
- **Code Generation Support**: Infrastructure for code generation (future phases)

## Project Structure

```
PLC/
├── .github/
│   └── workflows/
│       └── classroom.yml          # GitHub Classroom workflow
├── .idea/
│   └── vcs.xml                    # IntelliJ VCS configuration
├── main/                          # Compiled Java classes
│   ├── ast/
│   │   └── nodes/                 # AST node implementations
│   │       ├── Node.class
│   │       ├── Program.class
│   │       ├── TranslationUnit.class
│   │       ├── declaration/       # Declaration nodes
│   │       ├── expr/              # Expression nodes
│   │       ├── ExternalDeclaration/
│   │       ├── For/
│   │       ├── Stmt/              # Statement nodes
│   │       └── type/              # Type nodes
│   ├── compileError/
│   │   ├── CompileError.class
│   │   └── typeErrors/            # Type-related error classes
│   │       ├── AccessIndexIsNotInt.class
│   │       ├── AppendTypesMisMatch.class
│   │       ├── ArgumentTypeMismatch.class
│   │       └── ... (additional error types)
│   ├── symbolTable/
│   │   ├── SymbolTable.class
│   │   ├── exceptions/
│   │   ├── item/
│   │   └── utils/
│   └── visitor/
│       ├── ASTEvaluator.class      # AST evaluation
│       ├── IndentRewriter.class    # Code formatting
│       ├── IVisitor.class
│       ├── NameAnalyzer.class      # Name analysis
│       ├── TestVisitor.class
│       ├── Visitor.class
│       └── typeAnalyzer/           # Type analysis (main focus)
├── src/                           # Java source files
│   ├── IndentToBraces.java
│   ├── SimpleLang.java            # Main compiler entry point
│   └── main/                      # Source code mirror of main/
├── tests/                         # Test cases
│   ├── type/                      # Type checking tests
│   │   ├── ArgumentMismatch-*.cpy/.out
│   │   ├── ExpressionNotMatchingTypes-*.cpy/.out
│   │   └── UnmatchedReturnType-*.cpy/.out
│   └── vuln/                      # Vulnerability tests
│       ├── NotDeallocatingPointer-*.cpy/.out
│       ├── UninitializedVariable-*.cpy/.out
│       └── UserControlledMalloc-*.cpy/.out
├── utilities/
│   └── antlr-4.13.1-complete.jar   # ANTLR runtime library
└── README.md                      # This file
```

## Prerequisites

- **Java Development Kit (JDK)**: Version 8 or higher
- **ANTLR**: Version 4.13.1 (included in utilities/)
- **IntelliJ IDEA**: Recommended IDE for development and testing

## Building the Project

### Using IntelliJ IDEA

1. Open the project in IntelliJ IDEA
2. Ensure the ANTLR plugin is installed and configured
3. The project should automatically recognize grammar files and generate parsers
4. Build the project using `Build > Build Project`

### Command Line Build

1. Ensure ANTLR JAR is in classpath:

   ```bash
   export CLASSPATH="utilities/antlr-4.13.1-complete.jar:$CLASSPATH"
   ```
2. Compile all Java source files:

   ```bash
   javac -cp "utilities/antlr-4.13.1-complete.jar" src/**/*.java
   ```

## Running the Compiler

The main entry point is `SimpleLang.java`. To compile a SimpleLang program:

```bash
java -cp ".:utilities/antlr-4.13.1-complete.jar" SimpleLang <input_file.cpy>
```

### Example

```bash
java -cp ".:utilities/antlr-4.13.1-complete.jar" SimpleLang tests/type/ArgumentMismatch-1.cpy
```

## Testing

The project includes comprehensive test suites in the `tests/` directory:

### Type Checking Tests

Located in `tests/type/`:

- **ArgumentMismatch**: Tests for function argument type mismatches
- **ExpressionNotMatchingTypes**: Tests for incompatible expression types
- **UnmatchedReturnType**: Tests for function return type violations

Each test consists of:

- `.cpy` file: SimpleLang source code with intentional errors
- `.out` file: Expected error output

### Vulnerability Tests

Located in `tests/vuln/`:

- **NotDeallocatingPointer**: Memory leak detection
- **UninitializedVariable**: Uninitialized variable usage detection
- **UserControlledMalloc**: User-controlled memory allocation vulnerabilities

### Running Tests

You can run tests manually or use the provided test framework. The compiler will output errors for each test case, which should match the expected `.out` files.

## Type Analysis Features

### Type Checking

The compiler performs static type checking for:

- **Primitive Types**: int, bool, string, etc.
- **Composite Types**: lists, arrays, structs
- **Function Types**: Parameter and return type compatibility
- **Expression Types**: Operator type compatibility
- **Assignment Types**: LHS/RHS type matching

### Error Detection

Comprehensive error reporting for:

- **Type Mismatches**: Incompatible operand types
- **Function Calls**: Wrong argument types/counts
- **Returns**: Return value type mismatches
- **Indexing**: Non-integer indices for arrays
- **Lists**: Incompatible element types
- **Pointers**: Memory management issues

### Vulnerability Analysis

Static detection of common security issues:

- **Use of Uninitialized Variables**
- **Memory Leaks**: Undeallocated dynamic memory
- **Buffer Overflows**: Potential through user-controlled allocation
- **Type Confusion**: Dangerous type conversions

## Architecture

### Core Components

1. **Parser**: ANTLR-generated lexer and parser
2. **AST Builder**: Constructs typed AST from parse tree
3. **Symbol Table**: Maintains type information across scopes
4. **Type Analyzer**: Performs type checking and inference
5. **Error Reporter**: Collects and formats error messages
6. **Code Generators**: Infrastructure for future code generation

### Design Patterns

- **Visitor Pattern**: Used extensively for AST traversal
- **Symbol Table**: Stack-based scope management
- **Factory Pattern**: For AST node and error creation
- **Strategy Pattern**: Different analysis strategies

## Development Workflow

1. **Parsing**: Convert source code to AST
2. **Name Analysis**: Resolve identifiers and build symbol table
3. **Type Analysis**: Check type compatibility and constraints
4. **Error Reporting**: Collect and display all detected issues
5. **Code Generation**: Prepare for target code emission (future phase)

## Contributing

This is an educational project for the PLC course. Please maintain academic integrity by completing your own implementation.

## License

This project is part of an academic assignment and is not licensed for external use.

## Authors

- Student: [Your Name]
- Course: Programming Language Concepts (PLC)
- Phase: 2 (Type Analysis)
