package org.example;

public class HelloApp {
    public static void main(String[] args){
        // Check if user provided a name
        if (args.length > 0) {
            String name = args[0];  // Get first argument
            System.out.println("Hello, " + name + "!");
        } else {
            // Default output (UC1)
            System.out.println("Hello World");
        }

    }
}
