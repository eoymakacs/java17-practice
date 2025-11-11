package com.example.jep395;

/* 
Key characteristics:

Auto-generates constructor, equals(), hashCode(), and toString().
Fields are final and the record is immutable.
Accessors are named after the components (p.x(), p.y()), not getX(). 
*/

public class RecordDemo {
    public static void main(String[] args) {
        Point p = new Point(3, 4);

        System.out.println(p.x());      // auto-generated accessor
        System.out.println(p.y());      
        System.out.println(p);          // auto-generated toString()
        System.out.println(p.distanceFromOrigin());
    }
}
