Phase 2 Assignment Link
[https://docs.google.com/document/d/13wGny0o6JbuuqhLIDN8PAY5SeDVgEpiIEkZ8cidPgr4/edit?usp=sharing](https://docs.google.com/document/d/13wGny0o6JbuuqhLIDN8PAY5SeDVgEpiIEkZ8cidPgr4/edit?usp=sharing)

Complete the project in this order:
1- Work with section 3-NameAnalysis from SimpleLang
2- Workshop 2
3- Implement NameAnalyzer class and build SymbolTable with desired architecture
4- Implement Optimizer class and perform optimization rules (you can create several classes for it)

Refer to GitHub Classroom instructions for uploading your code.

Good luck.

Low Quality
[https://drive.google.com/file/d/1gxGHfhMG3MjxaC5Re2hMVNmle3RkflAs/view?usp=sharing](https://drive.google.com/file/d/1gxGHfhMG3MjxaC5Re2hMVNmle3RkflAs/view?usp=sharing)

High Quality
[https://drive.google.com/file/d/1qyAn0cYPI8mM4qK79ceiJbD1QKZTJ0z7/view?usp=sharing](https://drive.google.com/file/d/1qyAn0cYPI8mM4qK79ceiJbD1QKZTJ0z7/view?usp=sharing)



### **Second Computer Assignment**

**Compiler Design Course**

**Spring 1404**

## **Table of Contents**

1. **Table of Contents** ................................................................ 1
2. **Introduction** ........................................................................ 2
3. **Assumptions in Tests** ......................................................... 2
4. **Name Analysis Errors** ........................................................ 3
   1. Use of an undefined variable
   2. Use of an undefined function
5. **Optimizations** ....................................................................... 5
   1. Unused variables and parameters (For Computer Engineering students only)
   2. Statements after a `return`
   3. Ineffective statements (without side effects)
   4. Multiple Assignment statements
   5. Substitution of `typedef`s and constant values (For Computer Engineering students only)
6. **Reachability Analysis from `main`** .................................... 8

---

### **1. Introduction**

In the first phase of the project, you implemented the lexical analyzer (lexer) and parser for the **CPY** language and built its AST. In this phase, you are expected to design a **Symbol Table** for the language and create a `NameAnalyzer` visitor. This visitor should traverse the AST, overriding the `visit` method from the `Visitor` interface for all relevant nodes to store information about functions and variables in the Symbol Table and perform necessary checks on each node.

After that, you must perform a **code optimization** step. The goal of this stage is to identify and remove parts of the code that are unused, dead, or non-essential in order to produce a simpler, more readable, and more efficient program. Code optimization not only leads to lower resource consumption but also simplifies the process of generating machine code and makes subsequent analyses much easier. You can implement the `NameAnalyzer` and the optimization logic in separate visitor classes.

---

### **2. Assumptions in Tests**

* When visiting  **function calls** , you only need to check for the existence of the function by its **name** and the  **number of arguments** . There is no need to perform type checking.
* If a test case contains  **Name Analysis errors** , you must  **only print the errors** . In this situation, optimizations should not be performed, and the output from phase one should not be printed.
* If there are no Name Analysis errors, you must **perform the optimizations** and then print the final optimized code. When lines of code are removed, the subsequent lines should shift up. Any extra blank lines in the sample outputs are purely for better display and should not appear in the final output.

---

### **3. Name Analysis Errors**

#### **3.1 Use of an undefined variable**

Before any variable is used, it must first be declared within its corresponding scope. If a variable is used before it is declared, the following error should be generated:

`Line:<LineNumber>-> <Variable> not declared`

#### **3.2 Use of an undefined function**

This error occurs when the program attempts to call a function that has not been defined. The following error should be generated:

`Line:<LineNumber>-> <Function> not declared`

(Note: You should **not** flag built-in functions that are typically included, such as `printf` and `scanf`, as errors).

---

### **4. Optimizations**

Note: The sample test cases are written in C. Your final output must be the most optimized version of the code in the **CPY** format. You can apply the optimization rules before or during the CPY conversion. The key is that your final output should be the most optimal result.

#### **4.1 Unused variables and parameters (For Computer Engineering students only)**

In many C programs, variables are declared within a function body or passed as parameters to a function but are never actually used in any computations or decision-making processes. These should be identified and removed to produce lighter and more readable code. This requires that all corresponding **function calls** be corrected to match the new  **function signature** .

(For this optimization, we assume that changing the number of parameters in a function's signature will not cause a naming conflict with other functions.)

#### **4.2 Statements after a `return`**

In a program, any statements written after a `return` statement within the same scope will never be executed. This is considered  **dead code** . This optimization involves removing such unreachable statements. The program's behavior must remain unchanged after the optimization.

#### **4.3 Ineffective statements (without side effects)**

Any statement or expression that is executed but does not change the state of any variables and has no effect on the program's output (i.e., has no  **Side Effect** ) should be removed.

#### **4.4 Multiple Assignments**

If a variable is assigned a value multiple times in a row, but its intermediate values are never used, all previous assignments can be removed. Only the very last assignment before the variable is next used should be kept.

#### **4.5 Substitution of `typedef`s and constant values (For Computer Engineering students only)**

In C programs, `typedef` and `const` are often used to simplify syntax or manage constant values. Through  **Static Analysis** , these abstract names can be replaced with their actual types or values. This makes the code structure clearer and the data types more explicit.

---

### **5. Reachability Analysis from `main`**

One of the most important optimization techniques in this project is based on  **Reachability Analysis** . The foundation of this optimization is the removal of parts of the program that are never reached during the program's execution flow starting from the `main` function.

Only the parts of the program that are actually reachable from the `main` function should remain. A function or piece of code is considered "reachable" if there is a direct or indirect chain of function calls starting from `main` that leads to it. Any function or code segment for which no such path from `main` exists is considered **dead code** and must be removed.

Therefore, the final optimized version of the program will only contain the code that is essential for its actual execution. This analysis must be performed with precision, based on a traversal starting from `main`. The goal is to ensure that no function that plays no role in the actual execution path remains in the final output.
