import java.util.InputMismatchException;
import java.util.Random;
import java.util.Scanner;

/**
 * A configurable Number Guessing Game built with clean OOP principles.
 * 
 * Features:
 * - Dynamic difficulty selection
 * - Attempt bounds and score tracking
 * - Robust input validation and error handling
 * - Replay functionality
 */
public class Main {

    private static final Scanner scanner = new Scanner(System.in);
    private static final Random random = new Random();

    public static void main(String[] args) {
        System.out.println("==========================================");
        System.out.println("   WELCOME TO THE NUMBER GUESSING GAME!   ");
        System.out.println("==========================================");

        boolean keepPlaying = true;
        int totalRounds = 0;
        int roundsWon = 0;

        while (keepPlaying) {
            totalRounds++;
            System.out.println("\n--- Round " + totalRounds + " ---");

            boolean won = playRound();
            if (won) {
                roundsWon++;
            }

            keepPlaying = askToReplay();
        }

        System.out.println("\n==========================================");
        System.out.println("               GAME OVER!                 ");
        System.out.printf(" Final Score: %d / %d rounds won!\n", roundsWon, totalRounds);
        System.out.println(" Thanks for playing! Have a great day.");
        System.out.println("==========================================");

        scanner.close();
    }

    /**
     * Executes a single round of the number guessing game.
     * @return true if the user guessed correctly; false if attempts were exhausted.
     */
    private static boolean playRound() {
        int maxRange = selectDifficulty();
        int maxAttempts = getMaxAttempts(maxRange);
        int targetNumber = random.nextInt(maxRange) + 1;

        System.out.printf("\nI have picked a number between 1 and %d.\n", maxRange);
        System.out.printf("You have %d attempts to guess it. Good luck!\n\n", maxAttempts);

        int attemptsUsed = 0;

        while (attemptsUsed < maxAttempts) {
            attemptsUsed++;
            int remaining = maxAttempts - attemptsUsed;

            int guess = getValidIntInput(String.format("Attempt [%d/%d] - Enter your guess: ", attemptsUsed, maxAttempts));

            if (guess == targetNumber) {
                System.out.printf("\n🎉 Outstanding! You guessed the correct number (%d) in %d attempt(s)!\n", 
                                  targetNumber, attemptsUsed);
                return true;
            } else if (guess < targetNumber) {
                System.out.print("📉 Too low!");
            } else {
                System.out.print("📈 Too high!");
            }

            if (remaining > 0) {
                System.out.printf(" Attempts remaining: %d\n\n", remaining);
            } else {
                System.out.println();
            }
        }

        System.out.printf("\n💥 Game Over! You ran out of attempts. The secret number was: %d\n", targetNumber);
        return false;
    }

    /**
     * Prompts user to select a difficulty level.
     */
    private static int selectDifficulty() {
        System.out.println("Select Difficulty Level:");
        System.out.println("1. Easy   (Range: 1 to 50)");
        System.out.println("2. Medium (Range: 1 to 100)");
        System.out.println("3. Hard   (Range: 1 to 500)");

        while (true) {
            int choice = getValidIntInput("Enter choice (1-3): ");
            switch (choice) {
                case 1: return 50;
                case 2: return 100;
                case 3: return 500;
                default:
                    System.out.println("Invalid choice. Please select 1, 2, or 3.");
            }
        }
    }

    /**
     * Determines the allowed attempts based on the maximum number range.
     */
    private static int getMaxAttempts(int maxRange) {
        if (maxRange == 50) return 7;
        if (maxRange == 100) return 7;
        return 10; // Hard mode
    }

    /**
     * Handles non-integer input gracefully to prevent InputMismatchException crashes.
     */
    private static int getValidIntInput(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return scanner.nextInt();
            } catch (InputMismatchException e) {
                System.out.println("⚠️  Invalid input! Please enter a valid integer.");
                scanner.next(); // Clear invalid input token
            }
        }
    }

    /**
     * Prompts the player to play again.
     */
    private static boolean askToReplay() {
        while (true) {
            System.out.print("\nDo you want to play another round? (y/n): ");
            String input = scanner.next().trim().toLowerCase();
            if (input.equals("y") || input.equals("yes")) {
                return true;
            } else if (input.equals("n") || input.equals("no")) {
                return false;
            }
            System.out.println("Invalid input! Please enter 'y' for yes or 'n' for no.");
        }
    }
}
