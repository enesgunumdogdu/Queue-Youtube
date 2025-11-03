# Queue Data Structure - Java Implementation

A simple demonstration of Queue data structure operations in Java using the LinkedList implementation.

## Overview

This project demonstrates the fundamental operations of a Queue data structure:
- **Offer**: Add elements to the queue
- **Poll**: Remove and return the first element
- **Peek**: View the first element without removing it
- **isEmpty**: Check if the queue is empty

## Project Structure

```
Queue-Youtube/
├── src/
│   └── Main.java          # Main implementation
├── out/                   # Compiled classes
├── README.md
└── Queue-Youtube.iml      # IntelliJ project file
```

## How to Run

1. Ensure you have Java installed (JDK 8 or higher)
2. Compile the project:
   ```bash
   javac src/Main.java
   ```
3. Run the main class:
   ```bash
   java -cp src Main
   ```

## Queue Operations Demonstrated

The program demonstrates the following queue operations:

1. **Creating a Queue**: Initialize an empty queue
2. **Checking Empty Status**: Verify if the queue is empty
3. **Adding Elements**: Add integers (15, 20, 30) to the queue
4. **Peeking**: View the first element without removal
5. **Polling**: Remove and retrieve the first element
6. **State Display**: Show queue contents at various stages

## Expected Output

```
Hello World
Queue initial state: []
Is queue empty? true
Is queue empty? false
Queue state 1: [15, 20, 30]
Queue first element = 15
Queue removed element = 15
Queue state 2: [20, 30]
```

## Video Tutorial

Slides and code for the video:

👉 https://youtu.be/yjXmB-CaReU

## Technologies Used

- Java
- Java Collections Framework (LinkedList, Queue)

