# Train Consist Management App - UC9

## Use Case 9: Group Bogies by Type (Collectors.groupingBy)

### Objective

The objective of this use case is to group bogies into categories using Java Stream API and `Collectors.groupingBy()`. The application organizes bogies into a `Map`, where each key represents a bogie type and the corresponding value is a list of bogies belonging to that category.

### Problem Statement

Railway administrators often need to organize bogies by category, such as Passenger and Goods, instead of viewing a flat list. Grouping improves reporting and data analysis by presenting related bogies together.

### Concepts Used

* Stream API
* Collectors.groupingBy()
* Map
* List
* Lambda Expressions
* Method References
* forEach()

### Requirements

* Create a `Bogie` class with `name`, `type`, and `capacity`.
* Create a `List<Bogie>`.
* Add passenger and goods bogies.
* Group bogies by type using `Collectors.groupingBy()`.
* Store the result in `Map<String, List<Bogie>>`.
* Display the grouped bogies.

### Expected Output

```text
Passenger :
Sleeper (72 Seats)
AC Chair (56 Seats)
First Class (24 Seats)

Goods :
Coal Wagon (0 Seats)
Oil Tanker (0 Seats)
```

### Learning Outcomes

* Understand how `Collectors.groupingBy()` works.
* Learn to transform a flat list into grouped data.
* Work with `Map<String, List<T>>`.
* Use Stream API for structured data processing.

### Author

Raju
