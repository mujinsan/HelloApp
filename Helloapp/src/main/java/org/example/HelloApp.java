package org.example;

public class HelloApp {
    public static void main(String[] args){
// Default value (UC3)
        String name = "World";

        // Check if user provided input (UC2)
        if (args.length > 0) {
            name = args[0];
        }

        // Output (UC1 + UC2 + UC3)
        System.out.println("Hello, " + name + "!");

    }
}
