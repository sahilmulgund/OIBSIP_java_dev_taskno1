import java.util.Random;
import javax.swing.JOptionPane;

public class GuessTheNumberGame {

    public static void main(String[] args) {
        final int MAX_ATTEMPTS = 7;
        final int MAX_ROUNDS = 3;
        int totalScore = 0;
        Random random = new Random();

        JOptionPane.showMessageDialog(null,
                "Welcome to Guess the Number!\n" +
                "You have " + MAX_ATTEMPTS + " attempts per round to guess the number between 1 and 100.\n" +
                "You will play " + MAX_ROUNDS + " rounds.\n" +
                "The faster you guess, the more points you earn!");

        for (int round = 1; round <= MAX_ROUNDS; round++) {
            int targetNumber = random.nextInt(100) + 1;
            boolean guessedCorrectly = false;

            for (int attempt = 1; attempt <= MAX_ATTEMPTS; attempt++) {
                String input = JOptionPane.showInputDialog(null,
                        "Round " + round + " - Attempt " + attempt + ":\n" +
                                "Enter your guess (1-100):");

                if (input == null) {  // User presses cancel or closes dialog
                    JOptionPane.showMessageDialog(null, "Game interrupted. Goodbye!");
                    System.exit(0);
                }

                int guess;
                try {
                    guess = Integer.parseInt(input);
                } catch (NumberFormatException e) {
                    JOptionPane.showMessageDialog(null, "Please enter a valid number.");
                    attempt--;  // Don't count invalid input as an attempt
                    continue;
                }

                if (guess < 1 || guess > 100) {
                    JOptionPane.showMessageDialog(null, "Your guess must be between 1 and 100.");
                    attempt--;  // Don't count invalid input as an attempt
                    continue;
                }

                if (guess == targetNumber) {
                    guessedCorrectly = true;
                    int pointsEarned = MAX_ATTEMPTS - attempt + 1;  // More points for fewer attempts
                    totalScore += pointsEarned;
                    JOptionPane.showMessageDialog(null,
                            "Congratulations! You guessed the number!\n" +
                                    "Points earned this round: " + pointsEarned);
                    break;
                } else if (guess < targetNumber) {
                    JOptionPane.showMessageDialog(null, "Too low! Try again.");
                } else {
                    JOptionPane.showMessageDialog(null, "Too high! Try again.");
                }
            }

            if (!guessedCorrectly) {
                JOptionPane.showMessageDialog(null,
                        "Sorry, you didn't guess the number this round.\n" +
                        "The number was: " + targetNumber);
            }
        }

        JOptionPane.showMessageDialog(null,
                "Game over!\nYour total score after " + MAX_ROUNDS + " rounds is: " + totalScore);

        System.exit(0);
    }
}
