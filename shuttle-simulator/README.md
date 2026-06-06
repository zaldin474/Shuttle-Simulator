# Shuttle Charging Simulator

An event-driven simulation of an electric shuttle charging station using a custom **Max-Heap Priority Queue**.

## Features
- Custom MaxHeapPQ implementation (no Java PriorityQueue used)
- Priority-based scheduling (shuttles with higher priority served first)
- Event-driven simulation with arrival and service times
- 14 sample test cases included

## Concepts Demonstrated
- Heap data structure (Max-Heap)
- Priority Queue ADT
- Event-driven simulation
- Comparable interface

## How to Run
```
javac src/*.java -d bin/
java -cp bin Simulator < sample_input1.txt
```
