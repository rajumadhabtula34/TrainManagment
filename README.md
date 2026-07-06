# Train Consist Management App - UC8

## Use Case 8: Filter Passenger Bogies Using Streams

### Objective

The objective of this use case is to filter passenger bogies based on their seating capacity using the Java Stream API. The application demonstrates a functional programming approach by selecting only those bogies that satisfy a given condition.

### Problem Statement

Railway administrators often need to identify only high-capacity passenger bogies for planning and reporting. Instead of using traditional loops, Java Streams provide a concise and readable way to filter data based on business rules.

### Concepts Used

* Stream API
* stream()
* filter()
* Lambda Expressions
* collect()
* Collectors.toList()
* forEach()
* Method References

### Requirements

* Reuse the `Bogie` class.
* Create a `List<Bogie>`.
* Add:

  * Sleeper (72)
  * AC Chair (56)
  * First Class (24)
* Filter bogies with capacity greater than **60**.
* Store the filtered result in a new list.
* Display the filtered bogies.

### Expected Output

```text
Passenger Bogies with Capacity > 60:
Sleeper - 72 Seats
```

### Learning Outcomes

* Understand the Java Stream API.
* Learn to filter collections using `filter()`.
* Use lambda expressions for concise business logic.
* Convert streams back to collections using `Collectors.toList()`.
* Improve code readability through functional programming.

### Author

Raju
