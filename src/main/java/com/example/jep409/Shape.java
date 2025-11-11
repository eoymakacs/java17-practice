package com.example.jep409;

/* 
Key Takeaways:
| Keyword               | Meaning                                         |
| --------------------- | ----------------------------------------------- |
| `sealed`              | Restricts which classes can extend/implement it |
| `permits`             | Explicit list of allowed subclasses             |
| `final` subclass      | Cannot be extended further                      |
| `non-sealed` subclass | Can be extended normally                        |


So:
    - Circle and Rectangle are final (cannot be subclassed).
    - Triangle is non-sealed, meaning others can extend Triangle freely.
    - Only these three can implement Shape — no one else.
 */
public sealed interface Shape permits Circle, Rectangle, Triangle {
    double area();
}

