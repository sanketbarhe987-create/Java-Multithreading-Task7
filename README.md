# Java Multithreading - Task 7

## Project Title
Multithreading - Synchronization & Locks

## Description
This project demonstrates thread safety using Java synchronization. Multiple users access a single shared printer resource using threads.

## Concepts Used
- Threads in Java
- Synchronization
- Shared resource handling
- Thread scheduling

## Files Structure
src/
 ├── Main.java
 ├── Printer.java
 └── UserThread.java

## How to Run
1. Open project in VS Code / IntelliJ
2. Compile:
   javac src/*.java
3. Run:
   java -cp src Main

## Output
Multiple users print documents one by one safely without conflict.

## Learning Outcome
- Learned thread synchronization
- Understood safe resource sharing
- Avoided race conditions