Phase 3 Assignment Link
[https://docs.google.com/document/d/1bbe47xOPw_rY_eOfeAAqd8rg7_jXm7ppASSr9MJVuFw/edit?usp=sharing](https://docs.google.com/document/d/1bbe47xOPw_rY_eOfeAAqd8rg7_jXm7ppASSr9MJVuFw/edit?usp=sharing)

Complete the project in this order:
1- Work with section 4-TypeAnalysis from SimpleLang
2- Implement VulnDetector class
3- Implement TypeEval class
4- Implement TypeCheck class

Refer to GitHub Classroom instructions for uploading your code.

Good luck.

Low Quality
[https://drive.google.com/file/d/1ccGykIJOobAFw5rC-1BwDwhTgICumaBL/view?usp=sharing](https://drive.google.com/file/d/1ccGykIJOobAFw5rC-1BwDwhTgICumaBL/view?usp=sharing)

High Quality
[https://drive.google.com/file/d/1oRKidzZJLKFBwny7JZ8kFJWg3QZsdcNY/view?usp=sharing](https://drive.google.com/file/d/1oRKidzZJLKFBwny7JZ8kFJWg3QZsdcNY/view?usp=sharing)



### **Third Computer Assignment**

**Compiler Design Course**

**Spring 1404**

## **Table of Contents**

1. **Table of Contents** ................................................................................... 1
2. **Introduction** ........................................................................................... 2
3. **Vulnerabilities to be Analyzed (For Computer Engineering students only)** ... 2
   1. Failure to free memory allocated with `malloc`
   2. Use of an uninitialized variable (`UninitializedVariable`)
   3. Memory allocation with user input (`UserControlledMalloc`)
4. **Type Check Errors** .............................................................................. 4
   1. Type mismatch of arguments with defined parameters (`ArgumentTypeMismatch`)
   2. Operands of an operator do not have the same type (`NonSameOperands`)
   3. Mismatch between the return value's type and the function's declared return type (`ReturnTypeMismatch`)

---

### **Introduction**

In the second phase of the project, **Name Analysis** errors were checked, and several optimizations were applied to the AST. In this phase, we intend to check for **type errors** and also analyze some security **vulnerabilities** that can occur in the CPY language.

To complete this phase, you will create `TypeChecker` and `VulnAnalysis` visitors. When an error is detected, you should create a new instance of the corresponding error, add it to an array (e.g., `typeErrors`), and finally, print all detected errors.

---

### **Vulnerabilities to be Analyzed (For Computer Engineering students only)**

You are expected to implement checks for the following vulnerabilities:

#### **1. Failure to free memory allocated with `malloc`**

This error indicates a  **Memory Leak** . It occurs when a block of memory is reserved using `malloc` but is never subsequently released using `free`.

#### **2. Use of an uninitialized variable (`UninitializedVariable`)**

This error indicates that a variable has been used before it was assigned an initial value. This can lead to unpredictable program behavior.

#### **3. Memory allocation with user input (`UserControlledMalloc`)**

This vulnerability occurs when the size argument for a `malloc` call is controlled directly or indirectly by user input. If the input value is not properly validated, the memory allocation process can be exploited.

---

### **Type Check Errors**

You are expected to implement checks for the following type errors:

#### **1. Type mismatch of arguments with defined parameters (`ArgumentTypeMismatch`)**

This **type error** occurs at compile time when the type of an argument sent to a function does not match the type of the corresponding parameter in the function's definition.

#### **2. Operands of an operator do not have the same type (`NonSameOperands`)**

This error occurs when the operands for a single operator have incompatible types. For example, adding an integer to a string is not a valid operation and would cause this error.

#### **3. Mismatch between the return value's type and the function's declared return type (`ReturnTypeMismatch`)**

This error occurs when the type of the value a function returns does not match the function's declared return type. For example, a function declared to return an integer that instead attempts to return a floating-point number or a string.

Good luck.
