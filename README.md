# Singly Linked List (Java)

A singly linked list of strings implemented from scratch in Java, built while studying Data Structures.

## Features
- `insertAtHead`, `insertLast`, `insertSecond`
- `deleteFromHead`, `deleteLast`, `delete(value)`
- `search(value)`, `printList()`
- `reverse()` (relinks the nodes, does not swap values)
- `concat(otherList)`

## Structure
- `ListNode.java` - a node with `info` and `link`, with constructors, getters and setters
- `LinkedList.java` - the list and its operations
- `Main.java` - a demo that exercises every operation

## Run
```bash
javac src/*.java
java -cp src Main
```
