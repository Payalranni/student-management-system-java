package util;

import java.util.Scanner;

public class InputHelper {

    private Scanner scanner;

    // Constructor
    public InputHelper() {
        scanner = new Scanner(System.in);
    }

    // Read Integer
    public int readInt(String message) {

        System.out.print(message);

        while (!scanner.hasNextInt()) {

            System.out.println("Invalid input. Please enter a number.");
            scanner.next();
            System.out.print(message);

        }

        int value = scanner.nextInt();
        scanner.nextLine(); // Clear newline

        return value;
    }

    // Read String
    public String readString(String message) {

        System.out.print(message);

        return scanner.nextLine();
    }

}
