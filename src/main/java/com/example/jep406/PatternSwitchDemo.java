package com.example.jep406;

/* 
Java 17:
-------
Pattern Matching for switch in Java 17 is a preview feature, so you must compile and run with --enable-preview and --release 17.

Compile (with preview enabled):
    javac --release 17 --enable-preview PatternSwitchDemo.java

Run:
    java --enable-preview PatternSwitchDemo

What this demonstrates:
| Pattern          | Meaning                                                        |
| ---------------- | -------------------------------------------------------------- |
| `case Integer i` | Matches if the object is an `Integer` and **binds** it to `i`. |
| `case String s`  | Matches and binds a `String`.                                  |
| `case Double d`  | Matches and binds a `Double`.                                  |
| `case null`      | Direct null-safe matching (no NullPointerException).           |
| `default`        | Fallback for anything else.                                    |

This eliminates:
    - Manual instanceof + cast chains
    - Null checks before switching
    - Repetitive boilerplate 

Java 21:
-------
    Pattern matching for switch is finalized, so no preview flag is required.
    This is why your IDE complains if your project is targeting Java 17 without enabling preview features.

*/

public class PatternSwitchDemo {

    public static String describe(Object obj) {
        return switch (obj) {
            case null             -> "It is null";
            case Integer i        -> "An Integer: " + (i * 2);
            case String s         -> "A String: " + s.toUpperCase();
            case Double d         -> "A Double: " + Math.round(d);
            case int[] arr        -> "An int array of length " + arr.length;
            default               -> "Something else: " + obj.getClass().getSimpleName();
        };
    }

    public static void main(String[] args) {
        System.out.println(describe(42));
        System.out.println(describe("hello"));
        System.out.println(describe(3.14));
        System.out.println(describe(new int[]{1,2,3}));
        System.out.println(describe(null));
    }
}

