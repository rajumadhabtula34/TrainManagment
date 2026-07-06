# Train Consist Management App - UC13

## Use Case 13: Compare Performance of Loop vs Stream

### Objective

The objective of this use case is to compare the execution time of a traditional `for` loop and the Java Stream API while calculating the total seating capacity of train bogies. The execution time is measured using `System.nanoTime()`.

### Problem Statement

Railway applications often process large collections of data. Developers should understand the performance characteristics of different approaches. This use case compares the time taken by a loop and a stream to perform the same aggregation task.

### Concepts Used

* System.nanoTime()
* Enhanced for Loop
* Stream API
* mapToInt()
* sum()
* Performance Measurement

### Requirements

* Create a list of bogies.
* Calculate the total seating capacity using a `for` loop.
* Calculate the total seating capacity using the Stream API.
* Measure execution time for both approaches using `System.nanoTime()`.
* Display the total capacity and execution time.

### Expected Output

```
Loop Total Capacity : 282
Loop Time : XXXXX ns

Stream Total Capacity : 282
Stream Time : XXXXX ns
```

(The execution time will differ on every run.)

### Learning Outcomes

* Learn how to measure execution time in Java.
* Compare traditional loops with the Stream API.
* Understand `mapToInt()` and `sum()`.
* Gain insight into basic performance benchmarking.

### Author

Raju
