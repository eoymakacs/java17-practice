package com.example.jep394;

/* 
Key change:
- if (obj instanceof String s) both checks the type and declares + casts the variable s.
- No separate cast line needed. 
*/
public class InstanceOfPatternDemo {

    public static void main(String[] args) {
        Object obj = "Hello Pattern Matching";

        // Before Java 17
        if (obj instanceof String) {
            String s = (String) obj; // explicit cast required
            System.out.println("Old style length: " + s.length());
        }

        // Java 17 pattern matching for instanceof
        if (obj instanceof String s) { // s is automatically cast and scoped
            System.out.println("New style length: " + s.length());
        }
    }
}

