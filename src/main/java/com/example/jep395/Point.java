package com.example.jep395;

// A record is a compact, immutable data carrier type.

public record Point(int x, int y) {

    // Optional: you can still add methods
    public double distanceFromOrigin() {
        return Math.sqrt(x * x + y * y);
    }
}

