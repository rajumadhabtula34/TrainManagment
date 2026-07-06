# Train Consist Management App - UC4

## Use Case 4: Maintain Ordered Bogie IDs (LinkedList)

### Objective

The objective of this use case is to maintain the train consist in its physical order using Java's `LinkedList`. The application demonstrates how to insert and remove bogies efficiently while preserving the sequence of the train.

### Problem Statement

A railway train consists of bogies connected in a specific order. Unlike `HashSet`, which does not maintain ordering, `LinkedList` preserves the sequence and allows efficient insertion and deletion of bogies from the beginning, middle, or end of the train.

### Concepts Used

* LinkedList
* add()
* add(index, element)
* removeFirst()
* removeLast()
* Order Preservation

### Requirements

* Create a `LinkedList<String>` to represent the train consist.
* Add the following bogies:

  * Engine
  * Sleeper
  * AC
  * Cargo
  * Guard
* Insert **Pantry Car** at index `2`.
* Remove the first and last bogies.
* Display the final ordered train consist.

### Expected Output

```text
Initial Train Consist:
[Engine, Sleeper, AC, Cargo, Guard]

After Adding Pantry Car:
[Engine, Sleeper, Pantry Car, AC, Cargo, Guard]

Final Train Consist:
[Sleeper, Pantry Car, AC, Cargo]
```

### Learning Outcomes

* Understand how `LinkedList` stores elements.
* Learn efficient insertion and deletion operations.
* Understand when `LinkedList` is preferred over `ArrayList`.
* Model the real-world train formation using a node-based collection.

### Author

Raju
