# Train Consist Management App - UC7

## Use Case 7: Sort Bogies by Capacity (Comparator)

### Objective

The objective of this use case is to sort passenger bogies based on their seating capacity using Java's `Comparator` interface. The application models each bogie as an object and applies custom sorting logic to arrange bogies in ascending order of capacity.

### Problem Statement

In a railway system, passenger bogies have different seating capacities. To support planning and reporting, the system should sort bogies by their capacity rather than displaying them in the order they were added.

### Concepts Used

* Custom Class
* List Collection
* Comparator Interface
* Comparator.comparingInt()
* Method Reference
* sort() Method

### Requirements

* Create a `Bogie` class with `name` and `capacity` fields.
* Create a `List<Bogie>`.
* Add:

  * Sleeper (72)
  * AC Chair (56)
  * First Class (24)
* Sort the list using `Comparator.comparingInt()`.
* Display the sorted bogies.

### Expected Output

```text
Passenger Bogies Sorted by Capacity:
First Class - 24 Seats
AC Chair - 56 Seats
Sleeper - 72 Seats
```

### Learning Outcomes

* Understand custom object collections.
* Learn to sort objects using `Comparator`.
* Use method references for cleaner code.
* Apply business rules through custom sorting.

### Author

Raju
