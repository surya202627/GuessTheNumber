package Game;

import java.util.Scanner;
import java.util.Random;

public class EnhancedGuessTheNumberGame {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();
        int bestScore = Integer.MAX_VALUE; // Tracks the best (lowest) attempts

        System.out.println("🎮 Welcome to the Enhanced Guess the Number Game! 🎮");

        boolean playAgain = true;
        while (playAgain) {
            // === DIFFICULTY SETUP ===
            System.out.println("\nChoose difficulty:");
            System.out.println("1. Easy (1-50, 15 attempts)");
            System.out.println("2. Medium (1-100, 10 attempts)");
            System.out.println("3. Hard (1-200, 5 attempts)");
            System.out.print("Enter choice (1-3): ");

            int difficulty = getValidIntInput(scanner, 1, 3);
            int lowerBound, upperBound, maxAttempts;

            switch (difficulty) {
                case 1:
                    lowerBound = 1;
                    upperBound = 50;
                    maxAttempts = 15;
                    break;
                case 2:
                    lowerBound = 1;
                    upperBound = 100;
                    maxAttempts = 10;
                    break;
                case 3:
                    lowerBound = 1;
                    upperBound = 200;
                    maxAttempts = 5;
                    break;
                default: // Shouldn't happen due to input validation
                    lowerBound = 1;
                    upperBound = 100;
                    maxAttempts = 10;
            }

            // === GAME SETUP ===
            int secretNumber = random.nextInt(upperBound - lowerBound + 1) + lowerBound;
            int attempts = 0;
            boolean hasWon = false;

            System.out.println("\nI'm thinking of a number between " + lowerBound + " and " + upperBound + ".");
            System.out.println("You have " + maxAttempts + " attempts. Good luck!");

            // === MAIN GAME LOOP ===
            while (attempts < maxAttempts && !hasWon) {
                System.out.print("\nAttempt " + (attempts + 1) + "/" + maxAttempts + ". Enter your guess: ");
                int guess = getValidIntInput(scanner, lowerBound, upperBound);
                attempts++;

                if (guess == secretNumber) {
                    hasWon = true;
                    System.out.println("🎉 Congratulations! You guessed it in " + attempts + " attempts!");

                    // Update best score
                    if (attempts < bestScore) {
                        bestScore = attempts;
                        System.out.println("🏆 New best score: " + bestScore + " attempts!");
                    }
                } else if (guess < secretNumber) {
                    System.out.println("⬆ Too low!");
                } else {
                    System.out.println("⬇ Too high!");
                }
            }

            // === GAME OVER HANDLING ===
            if (!hasWon) {
                System.out.println("\n😢 Game Over! The number was: " + secretNumber);
            }

            // === PLAY AGAIN PROMPT ===
            System.out.print("\nPlay again? (yes/no): ");
            String playAgainInput = scanner.next().toLowerCase();
            playAgain = playAgainInput.equals("yes") || playAgainInput.equals("y");
        }

        System.out.println("\nThanks for playing! Your best score was: " +
                (bestScore == Integer.MAX_VALUE ? "N/A" : bestScore + " attempts"));
        scanner.close();
    }

    // === HELPER METHOD: Validates integer input within a range ===
    private static int getValidIntInput(Scanner scanner, int min, int max) {
        while (true) {
            try {
                int input = scanner.nextInt();
                if (input >= min && input <= max) {
                    return input;
                } else {
                    System.out.print("Please enter a number between " + min + " and " + max + ": ");
                }
            } catch (Exception e) {
                System.out.print("Invalid input. Please enter a number: ");
                scanner.next(); // Clear invalid input
            }
        }
    }
}
