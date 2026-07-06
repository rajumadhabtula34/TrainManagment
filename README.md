# Train Consist Management App - UC3

## Use Case 3: Track Unique Bogie IDs (HashSet)

### Objective

The objective of this use case is to ensure that every bogie has a unique identification number. The application uses Java's `HashSet` collection, which automatically prevents duplicate values from being stored.

### Problem Statement

In a railway system, every bogie must have a unique ID. Using a `List` allows duplicate IDs, which can lead to inconsistent train records. To solve this problem, a `HashSet` is used to enforce uniqueness.

### Concepts Used

* Set Interface
* HashSet
* add()
* size()
* Automatic Duplicate Elimination

### Requirements

* Create a `HashSet<String>` to store bogie IDs.
* Add bogie IDs:

  * BG101
  * BG102
  * BG103
* Intentionally add duplicate IDs.
* Display the final set of unique bogie IDs.
* Display the total number of unique bogies.

### Expected Output

The duplicate IDs are ignored automatically, leaving only unique bogie IDs in the collection.

### Learning Outcomes

* Understand the difference between `List` and `Set`.
* Learn how `HashSet` automatically removes duplicates.
* Understand that `HashSet` does not preserve insertion order.
* Learn when to use `HashSet` in real-world applications.

### Author

Raju
