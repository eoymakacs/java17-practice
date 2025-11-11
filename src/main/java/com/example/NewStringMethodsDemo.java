package com.example;


/* Summary of Methods Shown
| Method                                       | Purpose                                     |
| -------------------------------------------- | ------------------------------------------- |
| `repeat(int)`                                | Repeat a string multiple times.             |
| `strip() / stripLeading() / stripTrailing()` | Unicode-aware whitespace removal.           |
| `lines()`                                    | Convert a string into a stream of lines.    |
| `isBlank()`                                  | Check for empty/whitespace-only string.     |
| `indent(int)`                                | Add or remove indentation from each line.   |
| `translateEscapes()`                         | Interpret escape sequences inside strings.  |
| `formatted(...)`                             | A cleaner alternative to `String.format()`. |

These make working with text easier, clearer, and less error-prone, especially compared to Java 8.
 */

public class NewStringMethodsDemo {

    public static void main(String[] args) {

        // 1) repeat(int count)
        String repeated = "Hi ".repeat(3);
        System.out.println(repeated); // Hi Hi Hi 

        // 2) strip(), stripLeading(), stripTrailing()
        // Uses Unicode-aware whitespace removal (unlike trim())
        String spaced = "   Hello World   ";
        System.out.println("'" + spaced.strip() + "'");          // 'Hello World'
        System.out.println("'" + spaced.stripLeading() + "'");   // 'Hello World   '
        System.out.println("'" + spaced.stripTrailing() + "'");  // '   Hello World'

        // 3) lines() — returns a Stream<String>
        String multiLine = "Java\n17\nRocks!";
        multiLine.lines().forEach(System.out::println);

        // 4) isBlank() — true if empty or only whitespace
        System.out.println("".isBlank());            // true
        System.out.println("   ".isBlank());         // true
        System.out.println("Hello".isBlank());       // false

        // 5) indent(n) — adds or removes indentation
        String original = "Hello\nWorld";
        System.out.println(original.indent(4));   // Each line indented by 4 spaces
        System.out.println(original.indent(-2));  // Removes 2 spaces (if present)

        // 6) translateEscapes() — interprets escape sequences
        String escaped = "Line1\\nLine2".translateEscapes();
        System.out.println(escaped); // Actually prints two lines

        // 7) formatted(...) — printf-style formatting, but cleaner
        String msg = "Name: %s, Age: %d".formatted("Alice", 30);
        System.out.println(msg);
    }
}

