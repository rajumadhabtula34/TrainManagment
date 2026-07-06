# Train Consist Management App - UC20

## Use Case 20: Exception Handling During Search Operations

### Objective

Prevent searching when the train has no bogies by validating the train state before executing the search.

### Concepts Used

- IllegalStateException
- Defensive Programming
- Fail-Fast Principle
- isEmpty()
- Runtime Exception
- try-catch

### Requirements

- Create an empty bogie collection.
- Check whether the collection is empty.
- Throw IllegalStateException if no bogies exist.
- Display a meaningful error message.
- Continue program execution after handling the exception.

### Expected Output

```text
Error : Train consist is empty. Search cannot be performed.
Program Continues...
```

### Learning Outcomes

- Learn defensive programming.
- Understand when to use IllegalStateException.
- Prevent invalid operations before they execute.
- Apply fail-fast validation in real-world applications.