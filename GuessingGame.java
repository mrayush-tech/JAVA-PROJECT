import java.util.Scanner;
import java.util.Random;

public class GuessingGame {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rand = new Random();

        int number = rand.nextInt(100) + 1; // 1 to 100
        int guess;
        int count = 0;

        System.out.println("Guess the number (1-100)");

        do {
            System.out.print("Enter your guess: ");
            guess = sc.nextInt();
            count++;

            if (guess > number) {
                System.out.println("Too High ");
            } else if (guess < number) {
                System.out.println("Too Low ");
            } else {
                System.out.println("Correct! ");
                System.out.println("Total guesses: " + count);
            }

        } while (guess != number);

        sc.close();
    }
}