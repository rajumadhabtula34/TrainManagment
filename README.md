# Train Consist Management App - UC14

## Use Case 14: Handle Invalid Capacity Using Custom Checked Exception

### Objective

The objective of this use case is to validate the seating capacity of a bogie using a custom checked exception. The application throws an `InvalidCapacityException` whenever a bogie's capacity is less than or equal to zero.

### Problem Statement

A passenger bogie cannot have zero or negative seating capacity. To prevent invalid objects from being created, the application validates the capacity during object creation and throws a meaningful exception when the input is invalid.

### Concepts Used

* Custom Checked Exception
* Exception Class
* extends Exception
* throw
* throws
* try-catch
* super()

### Requirements

* Create `InvalidCapacityException` by extending `Exception`.
* Validate capacity inside the `Bogie` constructor.
* Throw the custom exception when capacity is less than or equal to zero.
* Handle the exception using a `try-catch` block.
* Display an appropriate error message.

### Expected Output

```text
Sleeper - 72 Seats
Invalid Capacity! Capacity must be greater than zero.
Program Continues...
```

### Learning Outcomes

* Create custom checked exceptions.
* Understand the purpose of `throw` and `throws`.
* Perform validation during object creation.
* Handle exceptions gracefully without terminating the application.

### Author

Raju
