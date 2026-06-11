# Maze Solver 

A recursive maze solver I built in Java. It generates a random maze and finds the path from start to exit using backtracking, one of the more interesting algorithms I learned in my data structure course. 

## How it works 

The program generates a random maze, prints it, solve it, then prints the solved version with directional arrows showing the path taken.

It runs three times automatically 10x10, 20x20 and 30x30. so you can see how it handles different sizes. 

## What's in the code

| File | What it does |
|---|---|
| `Mazesolver.java` | Recursive solver + maze printer + main method |
| `MazeGenerator.java` | Generates a random solvable maze using DFS |

## How to run

```bash
javac Mazesolver.java
java MazeSolver.Mazesolver
```

## The algorithm

The solver uses **recursive backtracking**:

1. Find the `S` (start) cell
2. Try moving in 4 directions — up, down, left, right
3. Mark each visited cell with a directional arrow (`^` `v` `<` `>`)
4. If a direction leads to a dead end, backtrack and try another
5. Stop when it reaches `E` (exit)

The directional markers also prevent infinite loops — if the solver tries to revisit a cell, it sees the arrow and returns false immediately.

## What I learned

- How recursive backtracking works in practice
- Why marking visited cells is critical to avoid infinite loops
- How maze generation works (DFS with random wall removal)
- Testing with multiple input sizes (10x10, 20x20, 30x30)

Made as part of **CSC205AB** — Object-Oriented Programming and Data Structures  
Joao Cruz · April 2026