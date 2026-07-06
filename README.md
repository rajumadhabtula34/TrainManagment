# Train Consist Management App - UC15

## Use Case 15: Safe Cargo Assignment Using try-catch-finally

### Objective

The objective of this use case is to safely handle runtime cargo assignment failures using a custom runtime exception and structured exception handling.

### Concepts Used

- Runtime Exception
- Custom Runtime Exception
- throw
- try
- catch
- finally

### Requirements

- Create a custom runtime exception `CargoSafetyException`.
- Validate cargo assignment.
- Prevent petroleum from being assigned to rectangular bogies.
- Catch the exception.
- Execute cleanup logic using `finally`.
- Continue program execution.

### Expected Output
