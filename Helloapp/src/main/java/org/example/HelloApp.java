package org.example;

public class HelloApp {
    public static void main(String[] args){
        String name = "World"; // Default value

        // If names are provided
        if (args.length > 0) {

            StringBuilder nameBuilder = new StringBuilder();

            for (int i = 0; i < args.length; i++) {
                nameBuilder.append(args[i]);

                // Add comma except for last element
                if (i < args.length - 1) {
                    nameBuilder.append(", ");
                }
            }

            name = nameBuilder.toString();
        }

        // Final output
        System.out.println("Hello, " + name + "!");

    }
}
