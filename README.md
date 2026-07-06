# Train Consist Management App - UC12

## Use Case 12: Safety Compliance Check for Goods Bogies

### Objective

The objective of this use case is to validate railway safety rules for goods bogies using Java Stream API. The application checks whether every goods bogie satisfies the business rule that only cylindrical bogies may carry petroleum.

### Problem Statement

In railway logistics, different bogie shapes are designed for different cargo types. A cylindrical bogie carrying anything other than petroleum violates safety regulations. This use case validates all goods bogies using `allMatch()`.

### Concepts Used

* Stream API
* allMatch()
* Lambda Expressions
* Boolean Logic
* Business Rule Validation

### Requirements

* Create a `GoodsBogie` class with `shape` and `cargo`.
* Create a `List<GoodsBogie>`.
* Add multiple goods bogies.
* Use `allMatch()` to verify that every cylindrical bogie carries petroleum.
* Display whether the train is safety compliant.

### Expected Output

```text
Train is Safety Compliant.
```

If a cylindrical bogie carries any cargo other than petroleum, the application displays:

```text
Train is NOT Safety Compliant.
```

### Learning Outcomes

* Understand the purpose of `allMatch()`.
* Apply business rules using lambda expressions.
* Validate collections without manual loops.
* Learn declarative programming with the Stream API.

### Author

Raju
