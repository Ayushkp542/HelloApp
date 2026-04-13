/*
 * HelloApp.java - A simple Java application that extends UC4–UC6
 * by accepting zero or more command-line arguments and displaying
 * personalized greetings using an enhanced for loop.
 * If no arguments are provided, defaults to "World".
 * UC6 adds substring() to remove the trailing delimiter.
 *
 * UC 1: Display "Hello World"
 * UC 2: Display User Name
 * UC 3: Default to "World" if no name provided
 * UC 4: Display multiple names if provided
 * UC 5: Use enhanced for loop to process names
 * UC 6: Use substring() to remove trailing delimiter
 *
 * @author Developer Name
 * @version 1.0
 * @since UC1
 */

public class HelloApp {
    public static void main(String[] args) {
        // UC1: Always display "Hello World"
        System.out.println("Hello World");

        // UC5 + UC6: Enhanced for loop with substring cleanup
        if (args.length > 0) {
            StringBuilder greeting = new StringBuilder("Hello, ");
            for (String name : args) {
                greeting.append(name).append(", ");
            }
            // UC6: Remove trailing comma and space
            String finalGreeting = greeting.substring(0, greeting.length() - 2);
            System.out.println(finalGreeting + "!");
        } else {
            // UC3: Default to "World" if no arguments
            System.out.println("Hello, World!");
        }
    }
}