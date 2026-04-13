/*
 * HelloApp.java - A simple Java application that extends UC6–UC7
 * by accepting zero or more command-line arguments and displaying
 * personalized greetings. UC7 uses String.join() to efficiently
 * concatenate multiple names with a delimiter.
 *
 * UC 1: Display "Hello World"
 * UC 2: Display User Name
 * UC 3: Default to "World" if no name provided
 * UC 4: Display multiple names if provided
 * UC 5: Use enhanced for loop to process names
 * UC 6: Use substring() to remove trailing delimiter
 * UC 7: Use String.join() for efficient concatenation
 *
 * @author Developer Name
 * @version 1.0
 * @since UC1
 */

public class HelloApp {
    public static void main(String[] args) {
        // UC1: Always display "Hello World"
        System.out.println("Hello World");

        // UC7: Use String.join() for multiple names
        if (args.length > 0) {
            String joinedNames = String.join(", ", args);
            System.out.println("Hello, " + joinedNames + "!");
        } else {
            // UC3: Default to "World" if no arguments
            System.out.println("Hello, World!");
        }
    }
}