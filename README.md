# Train Consist Management App - UC6

## Use Case 6: Map Bogie to Capacity (HashMap)

### Objective

The objective of this use case is to associate each passenger bogie with its seating capacity using Java's `HashMap`. This demonstrates how key–value pairs can be used to model real-world relationships efficiently.

### Problem Statement

A railway system requires more than just the names of bogies. Each bogie must also store its seating capacity. By using a `HashMap`, each bogie name is mapped directly to its corresponding capacity, enabling fast retrieval and efficient data management.

### Concepts Used

* Map Interface
* HashMap
* put()
* entrySet()
* Map.Entry
* Key–Value Mapping

### Requirements

* Create a `HashMap<String, Integer>`.
* Store the following mappings:

  * Sleeper → 72
  * AC Chair → 56
  * First Class → 24
* Iterate through the map using `entrySet()`.
* Display each bogie along with its seating capacity.

### Expected Output

```text
Bogie Capacity Details:
Sleeper -> 72 Seats
AC Chair -> 56 Seats
First Class -> 24 Seats
```

> **Note:** The order of output may vary because `HashMap` does not maintain insertion order.

### Learning Outcomes

* Understand the `Map` interface and `HashMap`.
* Learn how to store and retrieve key–value pairs.
* Iterate over a map using `entrySet()`.
* Model real-world data relationships using maps.

### Author

Raju
