# CA1 — Phase 1: Lexical & Syntax Analysis (SimpleLang)

Overview

Phase 1 focuses on building the foundation of the SimpleLang compiler:

- Design and extend the ANTLR grammar (`.g4`) for SimpleLang
- Build the Abstract Syntax Tree (AST)
- Implement an AST builder (visitor) that converts parse trees to AST nodes

Links

- Project description: https://docs.google.com/document/d/18RIuqStWyISvjjyLEmcT2Q1JmrzZfby_Q3ltWZQgcwA
- Full documentation and notes: https://docs.google.com/document/d/1KPAIlITeqCa01SveT94TaV_eRSqzm8cw9KBq7fR50Aw

Prerequisites

- Java 11+ (JDK)
- ANTLR 4.13.1 (`utilities/antlr-4.13.1-complete.jar`)
- IntelliJ IDEA or another Java IDE (optional)

Getting started

1. Place `antlr-4.13.1-complete.jar` in `utilities/` if not present.
2. Open the project in IntelliJ or from the command line.
3. Generate parser/lexer from the grammar (if needed):

```bash
java -cp utilities/antlr-4.13.1-complete.jar org.antlr.v4.Tool \
  -visitor -listener -package com.compiler path/to/SimpleLang.g4
```

Implementation steps

1. Workshop 0 — Study the grammar and ANTLR basics.
2. Workshop 1 — Practice building AST nodes and visitors.
3. Implement AST node classes (base `Node`, `Expression`, `Statement`, specific nodes).
4. Extend the grammar rules to create and return AST nodes from parser actions.
5. Implement a `TestVisitor` or `ASTBuilder` that traverses the parse tree and constructs AST nodes.

Evaluation tasks and output

- The AST must correctly model program structure (locations, children, node types).
- Implement an evaluation method to report:
  - Number of statements per scope (function, if, loops)
  - Depth of expressions (unary/binary expression depths)
- Provide sample inputs and the exact output format described in the assignment for automatic grading.

Deliverables

- ANTLR grammar file(s) (`.g4`) in a logical location (e.g., `src/main/antlr/`)
- Java source files implementing AST nodes and the `ASTBuilder`
- Small test harness or `CompilerTestRunner` showing parsing → AST construction
- README (this file) describing how to run the phase

Tests

- Unit tests for AST node creation and visitor traversal (JUnit suggested)
- Integration: parse sample `.cpy` files and produce expected outputs

### Sample testcases (Phase 1)

Below are a few representative Phase 1 test files (located in `tests/tests_phase1/`) with the input snippet and the _expected output examples_ for the Phase 1 reporting task (statement counts per scope and simple expression depths). These are included to make the README more actionable for developers and graders.

Notes about assumptions used in these examples:

- Line numbers start at `1` (first line of file = Line 1).
- A `Function`'s statement count is the number of immediate statements in its body (e.g., a single `if` counts as 1).
- For expression depth: leaves (literals/identifiers) have depth `0`; a binary expression has depth `1 + max(depths of operands)`.
- These expected outputs are illustrative and assume the autograder uses similar counting rules—adjust if your implementation uses different conventions.

1. `tests/tests_phase1/01-func.cpy` — simple functions

Input (file):

```cpy
void foo():
    int a
end

void main():
    int a
end
```

Expected (example):

```
Line 1 -> Function with 1 statements   # foo (one declaration inside)
Line 5 -> Function with 1 statements   # main (one declaration inside)
```

2. `tests/tests_phase1/02-for.cpy` — for loop body counting

Input:

```cpy
void main():
    for (;;):
        int a
        int b
end
```

Expected (example):

```
Line 1 -> Function with 1 statements   # main has one statement (the for loop)
Line 2 -> For with 2 statements        # for-body contains two declarations
```

3. `tests/tests_phase1/03-if.cpy` — nested if/else counts

Input:

```cpy
void main():
    if (1):
        int a
    else if (0):
        int a
        int b
    else:
        int a
        int b
        int c
end
```

Expected (example):

```
Line 1 -> Function with 1 statements   # main has one statement (the if)
Line 2 -> If with 1 statements         # 'if' branch contains 1 declaration
Line 4 -> Else if with 2 statements    # 'else if' branch contains 2 declarations
Line 7 -> Else with 3 statements       # 'else' branch contains 3 declarations
```

4. `tests/tests_phase1/06-binery_exp.cpy` — simple binary expression depth

Input:

```cpy
int main():
    int a = 5
    int b = 5 + a
    return 0
end
```

Expected (example):

```
Line 1 -> Function with 3 statements        # a declaration, b declaration, return
Line 3 -> Expression with root + (depth=1)  # '5 + a' is a binary expression of depth 1
```

How to run the examples (suggested)

- Ensure your compiler/parser can read `.cpy` files and that your test runner prints the Phase 1 reports.

Example (command-line, adapt to your project):

```bash
javac -cp utilities/antlr-4.13.1-complete.jar -d build/classes src/**/*.java
java -cp "utilities/antlr-4.13.1-complete.jar:build/classes" com.compiler.SimpleLang tests/tests_phase1/03-if.cpy
```

Support

If you have questions, consult course materials in `Slides/` or contact the TA/instructor via course channels.

Documentation Link
[https://docs.google.com/document/d/1KPAIlITeqCa01SveT94TaV_eRSqzm8cw9KBq7fR50Aw/edit?tab=t.0#heading=h.3cpzrkt4m4f](https://docs.google.com/document/d/1KPAIlITeqCa01SveT94TaV_eRSqzm8cw9KBq7fR50Aw/edit?usp=sharing)

Phase 1 Assignment Link
[https://docs.google.com/document/d/18RIuqStWyISvjjyLEmcT2Q1JmrzZfby_Q3ltWZQgcwA/edit?tab=t.0](https://docs.google.com/document/d/18RIuqStWyISvjjyLEmcT2Q1JmrzZfby_Q3ltWZQgcwA/edit?usp=sharing)

Complete the project in this order:
1- Workshop 0 and working with SimpleLang Grammar
2- Workshop 1 and working with SimpleLang AST
3- Read the project description and Phase 1
4- Implement AST
5- Implement AST Traverser similar to TestVisitor

Refer to GitHub Classroom instructions for uploading your code.

Good luck.

If you are interested in the topics of this course and have enough time to fully think through and implement the projects, I think you can complete the projects even without watching the workshops.

IntelliJ IDEA Community Edition
[https://www.jetbrains.com/idea/download/download-thanks.html?platform=windows&amp;code=IIC](https://www.jetbrains.com/idea/download/download-thanks.html?platform=windows&code=IIC)
antlr-4.13.1
[https://www.antlr.org/download/antlr-4.13.1-complete.jar](https://www.antlr.org/download/antlr-4.13.1-complete.jar)
jdk-21.0.4
[https://download.oracle.com/java/21/archive/jdk-21.0.4_windows-x64_bin.msi](https://download.oracle.com/java/21/archive/jdk-21.0.4_windows-x64_bin.msi)

### **C Programming Language Documentation**

Compiler Design and Programming Languages

Spring 2025

---

### **Table of Contents**

1. **Introduction**
2. **General Structure**
   1. General Syntax Rules
   2. Comments
   3. Naming Rules (Identifiers)
   4. `typedef`
3. **Data Types**
   1. Basic Types
   2. Type Specifiers
   3. Describing Multiple Variables in One Line
   4. Defining Pointer Variables
4. **Operators**
   1. Memory Operators
   2. Arithmetic Operators
   3. Comparison Operators
   4. Bitwise Operators
   5. Logical Operators
   6. Assignment Operator
   7. Conditional Operator
   8. Operator Precedence
5. **Conditional Statements**
6. **Loops**
   1. `for` Loop
   2. `while` Loop
7. **References**

---

### **1. Introduction**

The **C programming language** was developed in the early 1970s by **Dennis Ritchie** at Bell Labs. It was designed for the development of the **Unix operating system** and quickly gained popularity. Before C, programming languages like B and Assembly were used for software system development, but C was able to provide better facilities for programmers. This language was initially developed to optimize hardware capabilities and increase the **efficiency**¹ of Unix, but due to its high capabilities, it soon expanded far beyond this operating system.

This language allows programmers to interact directly with system memory and hardware, while still benefiting from the features of **structured programming**². C was introduced as a replacement for low-level languages like **Assembly** , while maintaining high flexibility and performance. In 1989, a standard version of this language called **ANSI C** was introduced, which provided a standard and stable version of the C language. After that, other standards such as **C99** and **C11** were also introduced, which added new features to the language [1, 2].

The C programming language is an **imperative** and **compiled** language and is **statically typed** . After a successful compilation, the code in this language is converted to assembly code and then to machine code. The language is designed to give the user **low-level access** to memory. The existence of features like **pointers** and direct memory management has enabled C to be used in systems requiring memory optimization [1].

Due to its special features, this language has very important applications in the industry, some of which we will mention below.

In many **operating systems** such as Windows, Linux, and macOS, parts of them have been implemented using the C language [3]. One of the most important reasons for using this language in the development of operating systems is its high performance, precise memory control, and the possibility of low-level programming.

Furthermore, many other programming languages such as **C++, Java, and Python** have been developed under the influence of C. Many of Python's **Built-in Functions** , due to **performance**³ issues, are written in C. For example, if you try to implement the `max` function yourself in Python and compare it with the default `max()` function in Python by giving a large list as input, you will notice the performance difference between the two functions. Although the time complexity of both functions is the same, because the built-in functions in Python are implemented with the help of the C language, they have much better performance.

This language is used in many **embedded** and **real-time systems** as well as for communicating with **microcontrollers** and boards like Arduino, due to its speed and low-level access. In addition, C is also used in other cases such as **game engines** and the development of **compilers** . In many game engines like Unreal Engine, the C language has been used. Also, some famous databases like **MySQL** are written in C. Due to the high speed of this language, it has also been used in the implementation of some artificial intelligence libraries such as **OpenCV** [3].

Given the above, the importance of this language is largely clear to us. High speed, low-level access capabilities, and memory control in the C language, along with high flexibility and efficiency, have made it a very important language for implementing computer programs (especially programs that require low-level processing and access to hardware). If you are interested in learning more about C, you can study and review the contents of this [link](https://www.startertutorials.com/blog/data-types-c.html).

---

### **2. General Structure**

In the C programming language, the program code is located within a file with the `.c` extension. It is worth noting that in multi-file projects, we can also define files with the `.h` extension. However, in this project, we do not have multi-file code and will disregard this topic. A program in the C language is composed of the following parts:

- **Preprocessor Directives:** Includes instructions that start with `#` and are processed by the preprocessor before compilation. We will ignore these directives in this project.
- **Functions:** This language allows for the definition of functions. The execution of every program starts from the `main` function.
- **Variables:** Used to store data and must be defined before use.
- **Statements & Expressions:** Operations that the program performs, such as calculations, conditions, loops, and things like `sizeof` and `typedef`.
- **Comments:** Explanatory sections that are ignored by the compiler.

#### **2.1. General Syntax Rules**

The C language is **case-sensitive** . In this language, the presence of tab and space characters has no effect on the program's output. Details related to scope and program lines will be explained later.

#### **2.2. Comments**

In this language, comments can be displayed in two ways:

- Using `//`, which results in everything from that point to the end of the line being considered a comment.
- Using `/*` and at the end `*/`, which results in the entire section being considered a comment.

#### **2.3. Naming Rules (Identifiers)**

The names chosen for identifiers must follow these rules:

- They must only consist of characters `[A..Z]`, `[a..z]`, `_`, and digits. (There is no limit on the number of characters in a name in C).
- They must not start with a digit.
- They must not be equivalent to keywords. All keywords are listed in the table below:

|           |            |         |            |          |
| --------- | ---------- | ------- | ---------- | -------- |
| `break`   | `char`     | `const` | `continue` | `double` |
| `else`    | `float`    | `for`   | `if`       | `int`    |
| `long`    | `return`   | `short` | `signed`   | `sizeof` |
| `typedef` | `unsigned` | `void`  | `while`    |          |

- Each function name is unique.
- Variable names are unique in each **scope** , but in inner scopes, names from outer scopes can be reused. In this case, during that scope, the variable defined in the inner scope has precedence when used. This is known as **Variable Shadowing** (which you will learn about later in the course).

#### **2.4. `typedef`**

In the C programming language, there is a keyword called `typedef` which is used to define a new name for existing data types. In the example below, the term `BYTE` is defined for the `unsigned char` data type:

**C**

```
typedef unsigned char BYTE;
```

After the above definition, whenever you use the term `BYTE`, the compiler will consider it equivalent to `unsigned char`. In effect, an alias is defined for a specific type.

For example, it is conventional to use uppercase for the new name to remind the programmer that this data type was defined by themselves or another programmer and is an alias. However, lowercase letters can also be used, like in the example below:

**C**

```
typedef unsigned int counter;
```

---

### **3. Data Types**

Defining a variable in C specifies various properties of that variable. One of these properties is its **type** . In this language, four basic types can be used, which are as follows:

- `char`
- `int`
- `float`
- `double`
- `void`

#### **3.1. Type Specifiers**

In this language, using various **type specifiers** , changes can be made to the variable in question. Among the properties that can be specified when defining a variable are the amount of memory required for it and its storage method in memory. By combining different properties, new properties can also be created. For example, using the `long` keyword, a 32-bit number can be created. Then, by adding the `unsigned` keyword, it can be specified that the number should be stored and used in memory without a sign. A combination of these properties can also be used. As an example, a few examples of defining data types are shown in the table below:

| Type Definition     |
| ------------------- |
| `int`               |
| `long int`          |
| `long long int`     |
| `unsigned int`      |
| `unsigned long int` |
| `signed char`       |

#### **3.2. Describing Multiple Variables in One Line**

The C language supports the feature of describing multiple variables of the same type in one line. This is done by specifying the desired properties, then listing the names of the required variables with a `,` between them. In the image below, an example of this type of variable definition is shown.

**C**

```
int a, b, c;
float num1, num2;
```

#### **3.3. Defining Pointer Variables**

In addition to the types mentioned, variables of the **pointer** type can also be defined, such that they point to a location in memory. This type of variable is described during declaration by using `*` after the type.

**C**

```
int* ptr1;
char* name;
```

**1. Building the AST**

In this section, you need to construct the **Abstract Syntax Tree (AST)** for the given input code. To accomplish this, the following tasks must be implemented:

- **Define the nodes of the tree in the grammar** , which includes the ANTLR classes and the relationships (like inheritance) between them.
- **Create the nodes** within the grammar rules.
- **Add evaluation methods** to the tree nodes, which will be relevant for the evaluation section.

An AST is a tree representation of the source code that hierarchically displays its syntactic structure. It plays a crucial role in code parsing and processing. In this project, you need to create an AST for the input code.

**Note:** It's very important that the AST is designed and implemented correctly, as all subsequent phases of the project will rely on it. You can refer to the `SimpleLang` code to see how its AST is constructed.

To better understand the structure and implementation of the AST, it's recommended to follow these steps:

---

### **2. Defining AST Nodes**

Each linguistic element (such as statements, expressions, variables, and operators) should be defined as a separate class, which will serve as a node in the AST. The relationships between them must also be clearly structured.

- **Node Classes** :
- A base class (e.g., **Node** ) should be defined from which all other AST node classes will inherit.
- Specific classes for each part of the language (e.g., **Statement** and **Expression** ) should inherit from this base node. These nodes themselves can be part of a multi-level inheritance structure. For example, a `BinaryExpression` class might inherit from the `Expression` class.
- Keep in mind that in a language like Java, a class cannot inherit from more than one class simultaneously.
- **Node Relationships** :
- Each node must contain information relevant to its type (e.g., the operation type, variable values, or children).
- For example, nodes corresponding to binary operators must include fields to store their sub-nodes (children). These should be two fields to hold references to the left and right child operands. In Java, these fields would be variables of the base `Node` type, which hold instances of the child classes. These instances are created in the ANTLR grammar code.

---

### **3. Creating Nodes in the ANTLR Grammar**

To build the AST, you need to add code to each grammar rule to create the corresponding node. The necessary information can be taken directly from the tokens. Ultimately, you will return the created node.

In this stage, you build the AST tree by creating these nodes. For some grammar rules, it is sufficient to simply return the node created by a sub-rule.

---

### **4. Evaluation Method**

To be able to evaluate the constructed AST, you need to print the number of statements and the depth of expressions. You must perform this task in the nodes specified below.

#### **Number of Statements for Scopes**

Count the number of statements within the following nodes:

- Function nodes
- `for` and `while` loop nodes
- `if` nodes

Example: For an if block, if its body contains only a printf statement, the output should be 1.

Note: The statements within the parentheses that define a loop's condition (e.g., in a for loop) are not considered part of the statement count for the loop body.

When dealing with nested scopes, the statement counts are cumulative. For instance, in an `if` statement, we only count the statements in its immediate body. The statements in `else if` or `else` blocks are counted separately for their respective scopes.

**Important Considerations:**

- Variable declarations (e.g., `int a, b, c;`) are counted as statements.
- The expressions that define conditions (e.g., inside `if(...)` or `while(...)`) are **not** counted as statements.

#### **Depth of Expressions**

For the following node types, you must calculate and print their depth as described:

- Unary expression nodes
- Binary expression nodes

**Calculation Rules:**

- For **binary expressions** , the depth is **1 + the maximum depth of its operands** (left and right).
- For **unary expressions** , the depth is **1 + the depth of its operand** .
- For all other expression nodes (e.g., a variable or a literal value), the depth is considered **0** .

**Example:** In an expression with multiple operators of the same precedence, associativity rules from the C language determine the evaluation structure. For `a * b++`, the output for `b++` would be **1** , the output for the multiplication would be **2** , and the final output for the whole expression would be **3** .

---

### **5. Converting C to CPY (Special for Computer Engineering)**

Our goal in this project is to change the syntactic structure of C to a style similar to Python to improve readability and simplicity. The language will be called **CPY** . To achieve this, you must implement the following transformations:

- Code blocks and scopes should be defined by **indentation** (using spaces), like in Python, not by `{}`.
- The end of each line of code is marked by a **newline (`\n`)** , not a semicolon (`;`).
- The beginning of every block must start with a colon ( **`:`** ).
- The end of functions should use the keyword **`end`** instead of a closing brace `}`. The function block, like other blocks, will also start with a colon `:`.

**Additional Notes:**

- When writing the conditions for a `for` loop, semicolons ( **`;`** ) are still used. (See example).
- To reduce complexity, we will not have multi-line statements. Each statement is written on a single line.
- For testing purposes, **indentation** will follow the **PEP8** standard, which is equivalent to **4 spaces** .
- Using the **visitor pattern** is recommended for this part of the implementation.

The following example shows a piece of code in both C and its CPY equivalent to help you better understand the transformation.

---

### **6. Output Format**

The output should follow this precise format:

- `Line >- Function with X statements`
- `Line >- If with X statements`
- `Line >- Else with X statements`
- `Line >- Else if with X statements`
- `Line >- Expression with root Y` (where Y is the root operator or operand).

**Note:** If an expression consists of only one operand and no operators, the output should just be that operand.

---

### **7. Important Notes**

- All relevant project files must be available in your **GitHub repository** .
- In case of plagiarism detection, a score of **zero** will be given for the "C to CPY Conversion" section.
- The output format must be **exactly** as specified, as the outputs are auto-graded.
- Your final grade will be a combination of the public tests provided and another set of private tests that will be run after the submission deadline. You are advised to check your code against the provided tests thoroughly.
