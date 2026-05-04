import java.util.Random;
import java.util.Scanner;

public class GuessingGameHints {

    // Display menu
    public static void showMenu() {
        System.out.println("\n==== Number Guessing Game (With Hints) ====");
        System.out.println("1. Play Game");
        System.out.println("2. Exit");
        System.out.print("Choose an option: ");
    }

    // Input validation
    public static int getValidInt(Scanner scanner) {
        while (!scanner.hasNextInt()) {
            System.out.print("Invalid input. Please enter a number: ");
            scanner.next();
        }
        return scanner.nextInt();
    }

    // Hint system based on closeness
    public static void giveHint(int guess, int target) {
        int diff = Math.abs(guess - target);

        if (diff == 0) {
            System.out.println("Correct!");
        } else if (diff <= 5) {
            System.out.println("🔥 Very close!");
        } else if (diff <= 10) {
            System.out.println("👍 Close!");
        } else if (diff <= 20) {
            System.out.println("🤏 Not too far.");
        } else {
            System.out.println("❄️ Far off.");
        }

        if (guess < target && diff != 0) {
            System.out.println("Hint: Try a higher number.");
        } else if (guess > target && diff != 0) {
            System.out.println("Hint: Try a lower number.");
        }
    }

    // Game logic
    public static void playGame(Scanner scanner) {
        Random rand = new Random();
        int target = rand.nextInt(100) + 1;

        int guess = -1;
        int attempts = 0;

        System.out.println("\nI picked a number between 1 and 100.");
        System.out.println("Try to guess it!");

        while (guess != target) {
            System.out.print("Enter your guess: ");
            guess = getValidInt(scanner);
            attempts++;

            // Range validation
            if (guess < 1 || guess > 100) {
                System.out.println("Please enter a number between 1 and 100.");
                continue;
            }

            giveHint(guess, target);
        }

        System.out.println("You got it in " + attempts + " attempts!");
    }

    // Main method
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int choice = 0;

        while (choice != 2) {
            showMenu();
            choice = getValidInt(scanner);

            switch (choice) {
                case 1:
                    playGame(scanner);
                    break;
                case 2:
                    System.out.println("Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice. Pick 1 or 2.");
            }
        }

        scanner.close();
    }
}