import java.util.Scanner;
import java.util.Random;

public class NumberGuessingGame {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Random rand = new Random();

        int choice;

        do {
            System.out.println("\n===== NUMBER GUESSING GAME =====");
            System.out.println("1. Play Game");
            System.out.println("2. Exit");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    playGame(sc, rand);
                    break;

                case 2:
                    System.out.println("Thank you for playing 😊");
                    break;

                default:
                    System.out.println("Invalid choice! Try again.");
            }

        } while (choice != 2);

        sc.close();
    }

    // Game logic method
    static void playGame(Scanner sc, Random rand) {

        int number = rand.nextInt(100) + 1;
        int guess = 0;
        int attempts = 0;

        System.out.println("\nI have chosen a number between 1 and 100.");

        while (guess != number) {
            System.out.print("Enter your guess: ");
            guess = sc.nextInt();
            attempts++;

            if (guess > number) {
                System.out.println("Too High!");
            } else if (guess < number) {
                System.out.println("Too Low!");
            } else {
                System.out.println("🎉 Correct! Attempts: " + attempts);
            }
        }
    }
}
