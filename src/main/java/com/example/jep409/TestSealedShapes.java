package com.example.jep409;

public class TestSealedShapes {
    public static void main(String[] args) {
        Shape s1 = new Circle(4);
        Shape s2 = new Rectangle(3, 5);
        Shape s3 = new Triangle(6, 2);

        System.out.println("Circle area: " + s1.area());
        System.out.println("Rectangle area: " + s2.area());
        System.out.println("Triangle area: " + s3.area());
    }
}
