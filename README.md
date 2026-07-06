# Train Consist Management App - UC2

## Use Case 2: Add Passenger Bogies to Train (ArrayList Operations)

### Objective

The objective of this use case is to manage passenger bogies dynamically using Java's `ArrayList`. The application demonstrates how to add, remove, and search for bogies while maintaining their insertion order.

### Problem Statement

After initializing the train consist, the railway system should allow passenger bogies to be attached and detached dynamically. The system should also verify whether a particular bogie exists before performing further operations.

### Concepts Used

* List Interface
* ArrayList
* add()
* remove()
* contains()
* Dynamic Collections
* CRUD Operations

### Requirements

* Create an `ArrayList<String>` to store passenger bogies.
* Add the following bogies:

  * Sleeper
  * AC Chair
  * First Class
* Display the list.
* Remove **AC Chair** from the list.
* Check whether **Sleeper** exists using `contains()`.
* Display the final train consist.

### Expected Output

```
=====================================
   Train Consist Management App
=====================================

Passenger Bogies:
[Sleeper, AC Chair, First Class]

After Removing AC Chair:
[Sleeper, First Class]

Sleeper bogie is available.

Final Train Consist:
[Sleeper, First Class]
```

### Learning Outcomes

* Understand dynamic collections in Java.
* Perform CRUD operations using `ArrayList`.
* Learn how `add()`, `remove()`, and `contains()` work.
* Understand insertion order preservation in `ArrayList`.

### Author

Raju
