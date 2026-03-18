# Java Core Practice

A collection of practical examples demonstrating fundamental Java concepts. Each directory contains working code with simple examples to help you understand and apply these concepts.

## Table of Contents

- [OOP Concepts](#oop-concepts)
- [Data Structures](#data-structures)
- [Advanced Features](#advanced-features)

---

## OOP Concepts

### Abstraction

**What it is:** Abstraction is about showing only the essential features of an object and hiding the complex details. Think of it like a car dashboard - you see buttons and gauges, but you don't need to know how the engine works.

**Key points:**
- Uses `abstract` keyword to create abstract classes
- Abstract classes can have both abstract methods (no body) and concrete methods (with body)
- You cannot create objects directly from abstract classes

**Example:** `Vehicle` is abstract with an abstract `start()` method and a concrete `stop()` method. Different vehicles like `Car` provide their own `start()` implementation.

---

### Encapsulation

**What it is:** Encapsulation is about bundling data (variables) and methods together, then restricting direct access to the data. Like a bank - only authorized staff can access your account details.

**Key points:**
- Variables are marked `private` to hide them
- Public getter/setter methods provide controlled access
- Protects data from being set to invalid values

**Example:** `BankAccount` class keeps balance private and only allows deposits/withdrawals through methods that validate the amounts.

---

### Inheritance

**What it is:** Inheritance allows a new class to acquire properties and behaviors of an existing class. Think of it like genetics - children inherit traits from their parents.

**Key points:**
- Uses `extends` keyword to inherit from a parent class
- Child class gets all public/protected members of parent
- Child can add new features or override existing ones
- Promotes code reuse

**Example:** `Dog` inherits from `Animal` - it gets all animal features and can add dog-specific behaviors like `bark()`.

---

### Polymorphism

**What it is:** Polymorphism means "many forms" - the ability of a single method to behave differently based on the object calling it. Like a remote control's "power" button works differently for TV, AC, or DVD player.

**Key points:**
- Same method name, different implementations
- Enables flexible and dynamic code
- Method overriding (runtime polymorphism) is common
- Treats objects of different types uniformly

**Example:** `Animal` reference can point to `Cat` or `Dog`, and calling `sound()` produces different outputs based on the actual object.

---

### Interface

**What it is:** An Interface is a contract that defines what a class CAN do, not HOW it does it. Like a USB port specification - any device following it will work.

**Key points:**
- Uses `interface` keyword (not `class`)
- All methods are abstract by default (no body)
- A class can implement multiple interfaces
- Defines behavior that unrelated classes can share

**Example:** `Payment` interface defines `pay()` method. `CreditCardPayment` and `UPIPayment` implement it differently.

---

## Data Structures

### Collections

**What it is:** Collections are pre-built data structures that make storing and manipulating groups of objects easier. Like having different types of containers for different storage needs.

**Key points:**
- `ArrayList` - resizable array, fast access by index
- `LinkedList` - good for frequent insertions/deletions
- `HashSet` - stores unique items, fast lookups
- `HashMap` - key-value pairs, fast retrieval

**Example:** `ArrayList` stores fruits, allows adding/removing items dynamically, and provides methods like `size()` and iteration.

---

### Stream API

**What it is:** Stream API provides a powerful way to process collections of data in a declarative style. Like writing a recipe that describes WHAT to do, not HOW to do each step.

**Key points:**
- Processes data in a pipeline (chain of operations)
- Supports filtering, mapping, sorting, collecting
- Can process data sequentially or in parallel
- Makes code more readable and concise

**Examples:**
- **Filter** - `numbers.stream().filter(n -> n % 2 == 0)` keeps only even numbers
- **Map** - converts/transforms each element
- **Sorted** - arranges elements in order
- **Collect** - gathers results back into a collection

---

## Advanced Features

### Exception Handling

**What it is:** Exception handling is about gracefully dealing with errors that occur during program execution. Like having a backup plan when things go wrong.

**Key points:**
- `try` - code that might cause an error
- `catch` - code to handle specific errors
- `finally` - code that always runs (cleanup)
- `throw` - manually trigger an exception
- Prevents program crashes from unexpected errors

**Example:** Wrapping risky code (like file operations) in try-catch blocks to handle errors gracefully.

---

### File Handling

**What it is:** File handling allows programs to read from and write to files on your computer. Like reading a book or writing in a diary.

**Key points:**
- **Reading** - `FileReader`, `BufferedReader` for reading text files
- **Writing** - `FileWriter`, `BufferedWriter` for creating/saving files
- Always close files after use (use try-with-resources)
- Handle IO exceptions properly

**Examples:**
- Read data from existing files into your program
- Save program output to files for later use

---

### JDBC (Java Database Connectivity)

**What it is:** JDBC is the standard way for Java programs to connect to databases. Like having a universal remote that works with different TV brands.

**Key points:**
- Connect to databases (MySQL, PostgreSQL, etc.)
- Execute SQL queries (SELECT, INSERT, UPDATE, DELETE)
- Process results returned from database
- Handle database connections and resources properly

**Example:** Connect to database, execute a query, and retrieve/display results.

---

### Multithreading

**What it is:** Multithreading allows a program to run multiple tasks simultaneously. Like having multiple workers working on different tasks at the same time instead of one person doing everything sequentially.

**Key points:**
- Uses `Thread` class or `Runnable` interface
- Each thread runs independently
- Can improve performance for parallel tasks
- Requires care to avoid conflicts (thread safety)

**Examples:**
- **Extending Thread** - Create a class that extends `Thread` class
- **Implementing Runnable** - Create a class that implements `Runnable` interface
- Multiple threads can run tasks concurrently

---

## How to Use This Repository

1. Navigate to any concept directory
2. Run `javac *.java` to compile
3. Run `java Main` (or the appropriate main class) to execute

## Tips for Learning

- Start with **Encapsulation** and **Inheritance** - they're foundational
- Practice each concept with your own examples
- Try modifying the code to see what changes
- Use the concepts in small projects to reinforce learning

---

Happy coding! 🚀
