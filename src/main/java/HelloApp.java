/*
 * HelloApp.java - A simple Java application that extends UC4
 * by accepting zero or more command-line arguments and displaying
 * personalized greetings using an enhanced for loop.
 * If no arguments are provided, defaults to "World".
 *
 * UC 1: Display "Hello World"
 * UC 2: Display User Name
 * UC 3: Default to "World" if no name provided
 * UC 4: Display multiple names if provided
 * UC 5: Use enhanced for loop to process names
 *
 * @author Developer Name
 * @version 1.0
 * @since UC1
 */

public class HelloApp {
    public static void main(String[] args) {
        // UC1: Always display "Hello World"
        System.out.println("Hello World");

        // UC5: Enhanced for loop to process names
        if (args.length > 0) {
            for (String name : args) {
                System.out.println("Hello, " + name + "!");
            }
        } else {
            System.out.println("Hello, World!");
        }
    }
}