package org.example;

public class HelloApp {
    public static void main(String[] args){
        String name = "World"; // Default value

        if (args.length > 0) {

            StringBuilder nameBuilder = new StringBuilder();

            // Append names with comma
            for (String n : args) {
                nameBuilder.append(n).append(", ");
            }

            // Remove trailing ", "
            if (nameBuilder.length() > 0) {
                name = nameBuilder.substring(0, nameBuilder.length() - 2);
            }
        }

        // Final output
        System.out.println("Hello, " + name + "!");
    }
}
