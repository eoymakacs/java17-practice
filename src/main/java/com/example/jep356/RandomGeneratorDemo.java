package com.example.jep356;

import java.util.random.RandomGenerator;
import java.util.random.RandomGeneratorFactory;
import java.util.List;

/* 
Key Points:
| Feature                                           | Description                                                                |
| ------------------------------------------------- | -------------------------------------------------------------------------- |
| `RandomGenerator.getDefault()`                    | Returns the default PRNG for your JVM (currently L64X128Mix)               |
| `RandomGeneratorFactory.of("algorithm").create()` | Creates an instance of a specific PRNG                                     |
| `ints()` / `doubles()` / `longs()`                | Stream-based generation of random numbers                                  |
| Supports **jumpable and splittable generators**   | Useful in simulations, Monte Carlo, or parallel processing                 |

Why it matters:
    Replaces the old java.util.Random API with a more flexible and modern interface.
    Allows parallel-safe PRNGs and multiple algorithms in a consistent way.
    Works nicely with streams and modern Java functional style. 

Highlights:
    RandomGenerator.getDefault() → default RNG for JVM.
    RandomGeneratorFactory.of("algorithm").create() → choose specific PRNG algorithm.
    Streams (ints(), doubles()) → generate multiple random values cleanly.
    Independent RNGs replace .split() functionality.
    RandomGeneratorFactory.all() → lists all available PRNG algorithms.
*/

public class RandomGeneratorDemo {
    public static void main(String[] args) {

        // 1. Default RNG
        RandomGenerator defaultRng = RandomGenerator.getDefault();
        System.out.println("Default RNG int: " + defaultRng.nextInt(100));

        // 2. Specific algorithm RNG
        RandomGenerator rngL64X128 = RandomGeneratorFactory.of("L64X128Mix").create();
        System.out.println("L64X128Mix RNG double: " + rngL64X128.nextDouble());

        // 3. Generate multiple random numbers using stream
        List<Integer> randomNumbers = rngL64X128.ints(5, 0, 50)  // 5 numbers between 0-49
                                                .boxed()
                                                .toList();
        System.out.println("Random numbers list: " + randomNumbers);

        // 4. Independent RNG instance (replaces split)
        RandomGenerator independentRng = RandomGeneratorFactory.of("L64X128Mix").create();
        System.out.println("Independent RNG int: " + independentRng.nextInt(100));

        // 5. List available algorithms
        System.out.println("\nAvailable RandomGenerator algorithms:");
        RandomGeneratorFactory.all()
                              .forEach(factory -> System.out.println(factory.name()));
    }
}
