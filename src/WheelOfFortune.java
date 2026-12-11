import java.util.Scanner;
public class WheelOfFortune {
    public static void main(String[] args) {
        String[] words = {
                "JAVA",
                "GTA",
                "WINX",
                "GAME",
                "MAGICIAN"
        };

        Scanner scanner = new Scanner(System.in);

        int index = (int)(Math.random() * words.length);
        String secretWord = words[index];

        boolean[] revealed = new boolean[secretWord.length()];
        boolean[] guessedLetters = new boolean[26];

        int score = 0;
        int wrongAttempts = 0;
        int maxWrongAttempts = 6;
        boolean gameOver = false;

        System.out.println("========================");
        System.out.println(" WHEEL OF FORTUNE");
        System.out.println("=======================");
        System.out.println("Welcome!");
        System.out.println("Guess the hiden word!");

        displayWord(secretWord, revealed);

        while (gameOver == false) {
            System.out.println();
            System.out.println("Score: " + score);
            System.out.println("Непрв попытки: " + wrongAttempts);
            System.out.println("Attempts left: " + (maxWrongAttempts - wrongAttempts));
            System.out.print("Enter a letter : ");
            String guess = scanner.nextLine().toUpperCase();

            if (guess.length() != 1) {
                System.out.println("Please enter only 1 letter!");
                continue;
            }

            char letter = guess.charAt(0);
            if (letter < 'A' || letter > 'Z') {
                System.out.println("Invalid input! Use letters A-Z.");
                continue;
            }

            int letterIndex = letter - 'A';
            if (guessedLetters[letterIndex] == true) {
                System.out.println("You have already guessed this letter!");
                continue;
            }
            guessedLetters[letterIndex] = true;
            boolean found = false;

            for (int i = 0; i < secretWord.length(); i++) {
                if (secretWord.charAt(i) == letter) {
                    if (revealed[i] == false) {
                        revealed[i] = true;
                        score = score + 10;
                    }
                    found = true;
                }
            }

            if (found == false) {
                wrongAttempts = wrongAttempts + 1;
                System.out.println("Wrong letter!");
            } else {
                System.out.println("Correct letter!");
            }
            displayWord(secretWord, revealed);

            boolean won = true;
            for (int i = 0; i < revealed.length; i++) {
                if (revealed[i] == false) {
                    won = false;
                }
            }

            if (won == true) {
                System.out.println("Congratulations! You guessed the word!");
                gameOver = true;
            }

            if (wrongAttempts == maxWrongAttempts) {
                System.out.println("Game over! You lost!");
                gameOver = true;
            }
        }

        System.out.println();
        System.out.println("===== GAME RESULT =======");
        System.out.println("Secret word : " + secretWord);
        System.out.println(" Final score: " + score);
        System.out.println("цrong attempts: " + wrongAttempts);
        System.out.println("Thanks for playing!");

        scanner.close();
    }

    public static void displayWord(String secretWord, boolean[] revealed) {
        System.out.print("Word: ");
        for (int i = 0; i < secretWord.length(); i++) {
            if (revealed[i] == true) {
                System.out.print(secretWord.charAt(i) + " ");
            } else {
                System.out.print("_ ");
            }
        }
        System.out.println();
    }
}