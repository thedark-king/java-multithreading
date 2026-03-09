# Java Multithreading Project

This project contains examples demonstrating Java multithreading concepts.

## Project Structure

```
src/main/java/com/example/
├── ThreadExample.java          - Basic thread creation and execution
└── SynchronizedExample.java    - Thread synchronization example
```

## Examples

### ThreadExample
Demonstrates:
- Creating threads with `Thread` class
- Implementing `Runnable` interface
- Starting and joining threads
- Basic thread lifecycle

Run:
```bash
javac src/main/java/com/example/ThreadExample.java src/main/java/com/example/WorkerTask.java
java -cp src/main/java com.example.exmaple.ThreadExample
```

### SynchronizedExample
Demonstrates:
- Synchronized methods for thread-safe operations
- Race condition prevention
- Shared resource access

Run:
```bash
javac src/main/java/com/example/SynchronizedExample.java src/main/java/com/example/Counter.java
java -cp src/main/java com.example.SynchronizedExample
```

## Compilation & Execution

Compile all files:
```bash
javac src/main/java/com/example/*.java
```

## Requirements

- Java 8 or higher
