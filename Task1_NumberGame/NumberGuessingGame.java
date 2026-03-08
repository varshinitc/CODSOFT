package Task1_NumberGame;
import java.util.Random;
import java.util.Scanner;

public class NumberGuessingGame {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();
        int score = 0;
        String playAgain;

        do {
            int numberToGuess = random.nextInt(100) + 1;
            int attempts = 10;
            boolean guessedCorrectly = false;

            System.out.println("\n=== Number Guessing Game ===");
            System.out.println("I have generated a number between 1 and 100.");
            System.out.println("You have " + attempts + " attempts to guess it.\n");

            while (attempts > 0 && !guessedCorrectly) {
                System.out.print("Enter your guess: ");
                int userGuess = scanner.nextInt();
                attempts--;

                if (userGuess > numberToGuess) {
                    System.out.println("Too High! Try Again.");
                } else if (userGuess < numberToGuess) {
                    System.out.println("Too Low! Try Again.");
                } else {
                    System.out.println("Congratulations! You guessed the correct number.");
                    System.out.println("You took " + (10 - attempts) + " attempts.");
                    guessedCorrectly = true;
                    score++;
                }

                if (!guessedCorrectly && attempts > 0) {
                    System.out.println("Remaining attempts: " + attempts);
                }
            }

            if (!guessedCorrectly) {
                System.out.println("\nYou've run out of attempts!");
                System.out.println("The correct number was: " + numberToGuess);
            }

            System.out.println("\nTotal Score: " + score);
            System.out.print("\nDo you want to play again? (yes/no): ");
            playAgain = scanner.next();

        } while (playAgain.equalsIgnoreCase("yes"));

        System.out.println("\nThank you for playing! Final Score: " + score);
        scanner.close();
    }
}
