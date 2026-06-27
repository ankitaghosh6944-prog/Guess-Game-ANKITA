import java.util.Random;
import java.util.Scanner;

public class GuessGame {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rand = new Random();
        
        int numberToGuess = rand.nextInt(100) + 1;
        int guess = 0;
        
        System.out.println("Welcome to Guess Game!");
        System.out.println("Guess a number between 1 and 100:");
        
        while (guess != numberToGuess) {
            guess = sc.nextInt();
            
            if (guess < numberToGuess) {
                System.out.println("Too low! Try a bigger number.");
            } else if (guess > numberToGuess) {
                System.out.println("Too high! Try a smaller number.");
            } else {
                System.out.println("Correct! The number was " + numberToGuess);
            }
        }
        sc.close();
    }
}