# Train Consist Management App - UC10

## Use Case 10: Count Total Seats in Train (reduce)

### Objective

The objective of this use case is to calculate the total seating capacity of all passenger bogies using Java Stream API. The application transforms bogie objects into their seating capacities using `map()` and aggregates them into a single total using `reduce()`.

### Problem Statement

Railway administrators need to know the total seating capacity of a train for planning and reporting. Instead of manually adding capacities with loops, the Stream API provides a concise and readable aggregation mechanism.

### Concepts Used

* Stream API
* stream()
* map()
* reduce()
* Method References
* Integer::sum
* Aggregation

### Requirements

* Reuse the `Bogie` class.
* Create a `List<Bogie>`.
* Add:

  * Sleeper (72)
  * AC Chair (56)
  * First Class (24)
* Extract capacities using `map()`.
* Calculate the total using `reduce(0, Integer::sum)`.
* Display the total seating capacity.

### Expected Output

```text
Total Seating Capacity : 152
```

### Learning Outcomes

* Understand how `map()` transforms stream elements.
* Learn how `reduce()` aggregates multiple values into one.
* Use method references for concise code.
* Replace manual summation loops with functional programming.

### Author

Raju
