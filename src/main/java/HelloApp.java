/*
 * HelloApp.java - A simple Java application that extends HelloAppUC1 and UC2
 * by accepting a user's name as a command-line argument and displaying
 * a personalized greeting. If no name is provided, defaults to "World".
 *
 * UC 1: Display "Hello World"
 * UC 2: Display User Name
 * UC 3: Default to "World" if no name provided
 *
 * @author Developer Name
 * @version 1.0
 * @since UC1
 */

public class HelloApp {
    public static void main(String[] args) {
        // UC1: Always display "Hello World"
        System.out.println("Hello World");

        // UC2 + UC3: Display user name or default to "World"
        String name = (args.length > 0) ? args[0] : "World";
        System.out.println("Hello, " + name + "!");
    }
}