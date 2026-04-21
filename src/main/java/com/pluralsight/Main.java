package com.pluralsight;

import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        String[] quotes = {
                "Reach for the moon",
                "A stitch in time saves nine",
                "Veni, Vidi, Vici",
                "Better late than never",
                "No point in crying over spilled milk",
                "Early to bed, Early to rise",
                "Strive for Greatness",
                "Lies must not be told",
                "Conquer your fears",
                "Dream Big"
        };

        Scanner scanner = new Scanner(System.in);

        boolean continueLoop = true;
        Random random = new Random();

        while (continueLoop) {
            try {
                System.out.println("1. Enter a number between 1-10 to display a specific quote.");
                System.out.println("2. Enter 'R' to display a random quote.");
                System.out.print("Your choice: ");

                String input = scanner.next();

                if (input.equalsIgnoreCase("R")) {
                    int randomIndex = random.nextInt(quotes.length);
                    System.out.println(quotes[randomIndex]);
                } else {
                    int index = Integer.parseInt(input);
                    System.out.println(quotes[index - 1]);
                }

                System.out.print("Do you want to see another quote? (Y/N): ");
                String answer = scanner.next();

                if (answer.equalsIgnoreCase("N")) {
                    continueLoop = false;
                }
            } catch (Exception exception) {
                System.out.println("Invalid input. Please enter a number between 1 and 10 or 'R' for a random quote.");
                scanner.nextLine();
            }
        }

        scanner.close();
    }
}