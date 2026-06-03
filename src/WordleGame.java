import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Scanner;
import java.util.regex.Pattern;

public class WordleGame {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        String secretWord = RegExChallenge.allWords.get(random.nextInt(RegExChallenge.allWords.size())).toUpperCase();

        List<List<WordleResponse>> gameHistory = new ArrayList<>();
        int maxAttempts = 6;
        int currentAttempt = 1;
        boolean won = false;

        System.out.println("=============================================");
        System.out.println("            PLAYABLE WORDLE GAME             ");
        System.out.println("=============================================");
        System.out.println("Guess the secret 5-letter word!");
        System.out.println("[G] = Green (Correct Slot) | [Y] = Yellow (Wrong Slot) | [X] = Gray");
        System.out.println("---------------------------------------------\n");

        while (currentAttempt <= maxAttempts && !won) {
            System.out.print("Attempt " + currentAttempt + "/" + maxAttempts + " -> Enter guess: ");
            String guess = scanner.nextLine().trim().toUpperCase();

            if (guess.length() != 5 || !Pattern.matches("^[A-Z]+$", guess)) {
                System.out.println("Invalid input. Must be exactly 5 letters.\n");
                continue;
            }

            List<WordleResponse> roundResponse = new ArrayList<>();
            StringBuilder visualFeedback = new StringBuilder();

            for (int i = 0; i < 5; i++) {
                char guessedChar = guess.charAt(i);
                char secretChar = secretWord.charAt(i);

                if (guessedChar == secretChar) {
                    roundResponse.add(new WordleResponse(guessedChar, i, LetterResponse.CORRECT_LOCATION));
                    visualFeedback.append("[").append(guessedChar).append(":G] ");
                } else if (secretWord.indexOf(guessedChar) >= 0) {
                    roundResponse.add(new WordleResponse(guessedChar, i, LetterResponse.WRONG_LOCATION));
                    visualFeedback.append("[").append(guessedChar).append(":Y] ");
                } else {
                    roundResponse.add(new WordleResponse(guessedChar, i, LetterResponse.WRONG_LETTER));
                    visualFeedback.append("[").append(guessedChar).append(":X] ");
                }
            }

            gameHistory.add(roundResponse);
            System.out.println("Result: " + visualFeedback.toString());

            if (guess.equals(secretWord)) {
                won = true;
                break;
            }

            List<String> remainingPossibilities = RegExChallenge.wordleMatches(gameHistory);
            System.out.println("💡 RegEx Helper (Words still possible): " + remainingPossibilities);
            System.out.println();

            currentAttempt++;
        }

        System.out.println("\n---------------------------------------------");
        if (won) {
            System.out.println("Bravo! You found it: " + secretWord);
        } else {
            System.out.println("Out of turns! The word was: " + secretWord);
        }
        System.out.println("=============================================");

        scanner.close();
    }
}