# Quickselect in Kotlin

Partition in place into less-than, equal-to, and greater-than pivot regions. Continue in the region containing the requested rank. The kth-largest has ascending rank n−k+1.

## Big O complexity

O(n) expected time, O(n²) worst-case time, and O(1) auxiliary space.

## Run the example and tests

```sh
kotlinc Solution.kt Tests.kt -d example.jar
kotlin -classpath example.jar SolutionKt
kotlin -classpath example.jar Tests
```

Example output

```text
2
```
