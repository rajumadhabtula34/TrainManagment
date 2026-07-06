# Train Consist Management App - UC11

## Use Case 11: Validate Train ID & Cargo Code (Regex)

### Objective

The objective of this use case is to validate Train IDs and Cargo Codes using Java Regular Expressions (Regex). The application ensures that user input follows predefined formats before processing.

### Problem Statement

In a railway management system, Train IDs and Cargo Codes must follow standard formats to maintain data integrity. Invalid formats can lead to incorrect records and operational issues. This use case validates input using `Pattern` and `Matcher`.

### Concepts Used

* Regular Expressions (Regex)
* Pattern
* Matcher
* matches()
* Scanner
* Input Validation

### Requirements

* Read Train ID from the user.
* Read Cargo Code from the user.
* Validate Train ID using the regex `TRN-\\d{4}`.
* Validate Cargo Code using the regex `PET-[A-Z]{2}`.
* Display whether each input is valid or invalid.

### Expected Output

#### Valid Input

```text
Enter Train ID: TRN-1234
Enter Cargo Code: PET-AB

Valid Train ID
Valid Cargo Code
```

#### Invalid Input

```text
Enter Train ID: TRAIN12
Enter Cargo Code: PET-123

Invalid Train ID
Invalid Cargo Code
```

### Learning Outcomes

* Understand Regular Expressions in Java.
* Learn how to use `Pattern` and `Matcher`.
* Validate user input before processing.
* Improve application reliability through format enforcement.

### Author

Raju
