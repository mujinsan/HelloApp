package org.example;

public class HelloApp {
    public static void main(String[] args){
        String name = "World"; // Default value

        // If arguments are provided
        if (args.length > 0) {

            StringBuilder nameBuilder = new StringBuilder();
            boolean first = true;

            // Enhanced for loop
            for (String n : args) {
                if (!first) {
                    nameBuilder.append(", ");
                }
                nameBuilder.append(n);
                first = false;
            }

            name = nameBuilder.toString();
        }

        // Final output
        System.out.println("Hello, " + name + "!");

    }
}
