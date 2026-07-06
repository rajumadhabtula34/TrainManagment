# Train Consist Management App - UC5

## Use Case 5: Preserve Insertion Order of Bogies (LinkedHashSet)

### Objective

The objective of this use case is to maintain the train formation in the order in which bogies are attached while preventing duplicate entries. The application uses Java's `LinkedHashSet`, which combines the uniqueness of a `Set` with the insertion-order preservation of a linked structure.

### Problem Statement

In a railway system, each bogie should appear only once in the train formation. At the same time, the physical attachment order of bogies must be preserved. A `LinkedHashSet` satisfies both requirements by automatically removing duplicates and maintaining insertion order.

### Concepts Used

* Set Interface
* LinkedHashSet
* add()
* size()
* Automatic Duplicate Elimination
* Insertion Order Preservation

### Requirements

* Create a `LinkedHashSet<String>` to represent the train formation.
* Add the following bogies:

  * Engine
  * Sleeper
  * Cargo
  * Guard
* Attempt to add a duplicate bogie (`Sleeper`).
* Display the final train formation.
* Verify that duplicate bogies are not stored.

### Expected Output

```text
Train Formation:
[Engine, Sleeper, Cargo, Guard]

Total Bogies : 4
```

### Learning Outcomes

* Understand the difference between `HashSet` and `LinkedHashSet`.
* Learn how `LinkedHashSet` preserves insertion order.
* Prevent duplicate entries automatically.
* Model a train formation that is both unique and ordered.

### Author

Raju
