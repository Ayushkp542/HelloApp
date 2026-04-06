/*
 * HelloApp.java - A simple Java application that extends UC3
 * by accepting multiple names as command-line arguments and displaying
 * personalized greetings. If no names are provided, defaults to "World".
 *
 * UC 1: Display "Hello World"
 * UC 2: Display User Name
 * UC 3: Default to "World" if no name provided
 * UC 4: Display multiple names if provided
 *
 * @author Developer Name
 * @version 1.0
 * @since UC1
 */

public class HelloApp {
    public static void main(String[] args) {
        // UC1: Always display "Hello World"
        System.out.println("Hello World");

        // UC2 + UC3 + UC4: Display names or default to "World"
        if (args.length > 0) {
            // Loop through all arguments and greet each one
            for (String name : args) {
                System.out.println("Hello, " + name + "!");
            }
        } else {
            // Default case
            System.out.println("Hello, World!");
        }
    }
}