# Java Console Calculator

## Project Overview
A simple command-line calculator application built in Java that performs basic arithmetic operations: addition, subtraction, multiplication, and division.

## Objective
This project demonstrates fundamental Java concepts including:
- Object-Oriented Programming (OOP) principles
- Methods and method overloading
- Conditionals and loops
- Scanner for user input/output
- Error handling (divide-by-zero exception)

## Features
✅ Addition operation
✅ Subtraction operation
✅ Multiplication operation
✅ Division operation with divide-by-zero protection
✅ User-friendly menu interface
✅ Multiple calculations in a single session
✅ Input validation
✅ Graceful error handling

## Key Concepts Implemented
- **OOP**: Calculator class with static methods for operations
- **Methods**: Separate methods for each arithmetic operation
- **Conditionals**: If-else statements for validation and error handling
- **Loops**: While loop for continuous calculator operation
- **I/O**: Scanner class for getting user input and System.out for displaying output
- **Error Handling**: Divide-by-zero check to prevent runtime errors

## How to Run

### Prerequisites
- Java Development Kit (JDK) installed on your system
- VS Code, IntelliJ Community Edition, or any text editor
- Terminal/Command Prompt

### Steps
1. Clone this repository to your local machine
   ```bash
   git clone https://github.com/upethalaksiluni/java-console-calculator.git
   cd calculator-project
   ```

2. Compile the Java file
   ```bash
   javac Calculator.java
   ```

3. Run the calculator
   ```bash
   java Calculator
   ```

4. Follow the on-screen menu to perform calculations

## Usage Example
```
Welcome to Java Console Calculator!

========== CALCULATOR MENU ==========
1. Addition (+)
2. Subtraction (-)
3. Multiplication (*)
4. Division (/)
5. Exit
====================================
Enter your choice (1-5): 1
Enter first number: 10
Enter second number: 5
Result: 10.0 + 5.0 = 15.0
```

## Interview Questions & Answers

### 1. What is method overloading?
Method overloading is a feature that allows a class to have multiple methods with the same name but different parameters. Methods can differ by:
- Number of parameters
- Type of parameters
- Order of parameters

### 2. How do you handle divide-by-zero?
In this calculator, we check if the divisor (second number) equals 0 before performing the division. If it is 0, we display an error message and prevent the operation.
```java
if (num2 == 0) {
    System.out.println("Error: Cannot divide by zero!");
    return 0;
}
```

### 3. Difference between == and .equals()?
- **==**: Compares primitive values or object references (memory address)
- **.equals()**: Compares the actual content/value of objects (overridable method)
Example: `"hello" == "hello"` may be false, but `"hello".equals("hello")` is true

### 4. What are the basic data types in Java?
Java has 8 primitive data types:
- **byte**: 8-bit signed integer
- **short**: 16-bit signed integer
- **int**: 32-bit signed integer
- **long**: 64-bit signed integer
- **float**: 32-bit floating-point
- **double**: 64-bit floating-point
- **boolean**: true or false
- **char**: single 16-bit Unicode character

### 5. How is Scanner used for input?
Scanner is a class that parses primitive types and strings from input sources like user console input.
```java
Scanner scanner = new Scanner(System.in);
int num = scanner.nextInt();
double decimal = scanner.nextDouble();
String text = scanner.nextLine();
```

### 6. Explain the role of a loop.
A loop repeats a block of code multiple times until a condition becomes false. In this calculator, the while loop allows users to perform multiple calculations without restarting the program.

### 7. Difference between while and for loop?
- **while loop**: Used when the number of iterations is unknown; checks condition before execution
- **for loop**: Used when the number of iterations is known; iterates over a range or collection
Both are pre-test loops (condition checked before execution)

### 8. What is the JVM?
The Java Virtual Machine (JVM) is an abstract computing machine that enables a computer to run Java programs and programs written in other languages that are compiled to Java bytecode. It's the runtime environment for Java.

### 9. How is Java platform-independent?
Java achieves platform independence through the "write once, run anywhere" (WORA) principle:
1. Source code is compiled into bytecode (.class files)
2. The JVM interprets this bytecode for the specific operating system
3. Same bytecode runs on Windows, Linux, macOS, etc., without recompilation

### 10. How do you debug a Java program?
Methods to debug Java programs:
- Use print statements (System.out.println) to track variable values
- Use IDE debugging tools (breakpoints, step-through execution)
- Use try-catch blocks to catch exceptions
- Read stack traces to identify error locations
- Use logging frameworks like Log4j or SLF4J

## File Structure
```
calculator-project/
├── Calculator.java
├── README.md
└── task1.pdf
```

## Technologies Used
- Java 8 or higher
- Java Scanner class for input
- Java console I/O

## Author
H.T.Upetha Laksiluni

## License
Open source - Feel free to use and modify as needed

## Acknowledgments
- Java Documentation
- Interview preparation materials
