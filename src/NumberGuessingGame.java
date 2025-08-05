import java.util.Random;
import java.util.Scanner;

public class NumberGuessingGame {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();
        int rounds = 3;
        int totalScore = 0;

        System.out.println("🎮 Welcome to the Number Guessing Game!");

        for (int round = 1; round <= rounds; round++) {
            int numberToGuess = random.nextInt(100) + 1;
            int maxAttempts = 5;
            int attempts = 0;
            boolean guessedCorrectly = false;

            System.out.println("\n Round " + round + " begins!");
            System.out.println("Guess the number between 1 and 100");

            while (attempts < maxAttempts) {
                System.out.print("Enter your guess: ");
                int guess = scanner.nextInt();
                attempts++;

                if (guess == numberToGuess) {
                    System.out.println(" Correct! You guessed it in " + attempts + " attempts.");
                    int score = (maxAttempts - attempts + 1) * 10;  // Score logic
                    totalScore += score;
                    System.out.println(" You earned " + score + " points.");
                    guessedCorrectly = true;
                    break;
                } else if (guess < numberToGuess) {
                    System.out.println("⬆Too low!");
                } else {
                    System.out.println("⬇Too high!");
                }
            }

            if (!guessedCorrectly) {
                System.out.println(" You've used all attempts. The number was: " + numberToGuess);
            }
        }

        System.out.println("\n Game Over! Your Total Score: " + totalScore);
        scanner.close();
    }
}


