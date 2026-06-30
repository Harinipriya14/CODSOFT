import java.util.Scanner;

public class NumberGame {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        String playAgain;

        do {
            int number = (int)(Math.random() * 100) + 1;
            int maxAttempts = 5;
            boolean isGuessed = false;

            System.out.println("- - - - - - - - - - - - - - - - - - - -");
            System.out.println("- - - - - - - - - - - - - - - - - - - -");
            System.out.println("\nWelcome to Number Guessing Game!");
            System.out.println("Guess a number between 1 and 100");
            System.out.println("You have " + maxAttempts + " attempts.\n");
            System.out.println("- - - - - - - - - - - - - - - - - - - -");
            System.out.println("- - - - - - - - - - - - - - - - - - - -");

            for (int i = 1; i <= maxAttempts; i++) {
                System.out.print("Attempt " + i + ": ");
                int guess = sc.nextInt();

                if (guess > number) {
                    System.out.println("Too high!");
                } else if (guess < number) {
                    System.out.println("Too low!");
                } else {
                    System.out.println("Correct! You guessed it in " + i + " attempts.");
                    isGuessed = true;
                    break;
                }
            }

            if (!isGuessed) {
                System.out.println("Game Over! The number was: " + number);
            }

            System.out.print("\nDo you want to play again? (yes/no): ");
            playAgain = sc.next();
             System.out.println("");

        } while (playAgain.equalsIgnoreCase("yes"));

        System.out.println("Thanks for playing!");
        System.out.println("- - - - - - - - - - - - - - - - - - - -");
        System.out.println("- - - - - - - - - - - - - - - - - - - -");
        sc.close();
    }
}
