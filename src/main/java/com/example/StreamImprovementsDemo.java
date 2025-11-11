package com.example;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

/* 
Highlights of Improvements

| Feature                           | Description                                                                           |
| --------------------------------- | ------------------------------------------------------------------------------------- |
| `toList()`                        | New collector that returns an **immutable list** (simpler than `Collectors.toList()`) |
| `Stream.ofNullable()`             | Allows creating a stream from a nullable element (avoids null checks)                 |
| `Stream.iterate()` with predicate | Cleaner iteration with a termination condition                                        |
| `filter`, `map`, `forEach`        | Core API stays the same but works seamlessly with the new collectors and methods      |

Why it matters:
    Less boilerplate, more readable code
    Immutable lists by default, reducing accidental mutations
    Null-safe stream creation

*/

public class StreamImprovementsDemo {

    public static void main(String[] args) {
        List<String> names = Arrays.asList("Alice", "Bob", "Charlie", "David");

        // --- 1. Using the new toList() collector ---
        List<String> filteredNames = names.stream()
            .filter(name -> name.length() > 3)
            .map(String::toUpperCase)
            .toList(); // <-- new immutable list collector in Java 16+

        System.out.println("Filtered Names: " + filteredNames);

        // --- 2. Stream.ofNullable (Java 9+) with toList() ---
        String nullableName = null;
        List<String> optionalList = Stream.ofNullable(nullableName)
                                         .map(String::toLowerCase)
                                         .toList(); // returns empty list if null
        System.out.println("Optional List: " + optionalList);

        // --- 3. Using Stream.iterate with predicate (Java 9+) ---
        List<Integer> numbers = Stream.iterate(1, n -> n <= 10, n -> n + 1)
                                      .filter(n -> n % 2 == 0)
                                      .toList();
        System.out.println("Even Numbers: " + numbers);
    }
}
