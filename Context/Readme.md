
In the name of God

Competition Questions for the Compiler Design Course

Spring 1404

### **Table of Contents**

* **Important Notes** ................................................................ 2
* **Introduction** ........................................................................ 3
* **Sudoku** ................................................................................ 4
* **Eight Trucks** ....................................................................... 5
* **Bounded Model Checking** .................................................. 6

---

### **Important Notes**

* Submission will be conducted  **in person** , and you must be able to explain your code during the submission.
* The final output of your code is not the most critical part; what's important is that you can  **explain how you solved the problem by converting it into a SAT problem** .
* In the event of any academic dishonesty (plagiarism), a score of zero will be recorded.
* Please note that the outputs will be tested automatically, so the output format must **exactly match** the specifications provided.

---

### **Introduction**

**Symbolic Model Checking** is a Formal Verification technique used to verify the correctness and security of software and hardware systems. This technique is widely used in many different sectors to ensure the reliability of complex systems. It involves symbolically modeling systems and automating the verification process. One of the tools used for this purpose is Z3.

#### **What is Z3?**

Z3 is a powerful **Theorem Prover** developed by Microsoft Research. This tool is used for automated reasoning, meaning it can check whether a set of logical propositions and constraints are satisfiable.

#### **Constraint Solving**

In Z3, you define a series of constraints or logical propositions (e.g., `x + y < 10`, `x > 0`), and Z3 checks:

* Does a combination of values exist that satisfies all constraints? ( **SAT** )
* Or does no such combination exist? ( **UNSAT** )
* Or is the problem too complex for it to conclude? ( **UNKNOWN** )

If a solution exists, Z3 can produce a  **model** : an example assignment of values to the variables that satisfies all the constraints.

---

### **Sudoku**

The table below is a standard Sudoku puzzle where the numbers 1 to 9 must appear only once in each row, column, and 3x3 block.

The symbols `>` and `0` have been added to the Sudoku table:

* The `>` symbol means that the number on the right is **greater than** the number on the left.
* The `0` symbol means that the two numbers on either side of this symbol are  **consecutive** , meaning they have a difference of exactly 1.

Just like a regular Sudoku, this puzzle has a unique solution, and the goal is to find it. Solving the table manually would be very time-consuming (though you can try!), but the objective is to solve it using  **SMT Solving** .

For the final answer, you must return the  **9 numbers of the bottom-most row** .

---

### **Eight Trucks**

#### **Part 1:**

8 trucks carrying cargo must deliver their loads to a magic factory. Each truck has a capacity of **8000 kg** and can carry a maximum of  **8 packages** . The following loads must be delivered:

**These are "at least" requirements:**

* 4 packages of lettuce (each package is 800 kg)
* 1 package of tomatoes (each tomato package is 1100 kg)
* 8 packages of cucumbers (each cucumber package is 1000 kg)
* 10 packages of carrots (each carrot package is 2500 kg)
* 20 packages of cabbage (each cabbage package is 200 kg)

**Additional Constraints:**

* Cucumbers must be kept cool, and only  **3 of the 8 trucks are equipped with coolers** .
* Since lettuce is very fragile and valuable,  **no 2 packages of lettuce can be placed in the same truck** .

You must calculate the **maximum number of tomato packages** that can be delivered.

*Hint: If you do not use the `maximize` command, you will need to run the program multiple times and perform a binary search on the possible answers.*

#### **Part 2:**

Solve the problem from Part 1 with the following additional requirement:

* Since tomatoes and carrots do not get along,  **they cannot be placed in the same truck** .

As in Part 1, you must calculate the **maximum number of tomato packages** that can be delivered.

---

### **Bounded Model Checking**

Consider the following piece of code:

```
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
if (x == y) {
  crash;
}
```

The question mark after the `if` means that the condition can be either **True or False** depending on the input (i.e., it is a nondeterministic choice).

You must find the values of **n between 1 and 10** for which the program reaches the `crash` statement. **Concatenate** the resulting answers to form the final response. For example, if the answers are 2, 4, and 8, the final value you should return is  **248** .

---

### **Test Correctness / Z3 Installation**

**Install z3:**

* **Link:** `https://github.com/Z3Prover/z3/releases`
* **Required Version:** `z3-4.14.1`
* Download `z3-4.14.1-x64-win` or `z3-4.14.1-x86-win` depending on your system architecture (64-bit or 32-bit).
* First, download the archive.
* Then, extract it in the **C:\** drive.
* Rename the folder to  **z3** .
* Download the libz3java.dll file from the link below and add it to C:\z3\bin:
  https://git.fortiss.org/af3/af3-backup/-/blob/master/com.microsoft.z3/lib/x64/libz3java.dll
* Add the path `C:\z3\bin` to your system's  **environment variables** .
* At this point, if you run your code again, you might get an error that configuration files are not found in the project path. To fix this, you must **copy all the contents inside `C:\z3\bin` and paste them into the PROJECT PATH** specified in the error message.
* Try running it one more time.
