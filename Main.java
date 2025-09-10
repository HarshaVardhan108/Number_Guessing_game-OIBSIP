import java.util.Random;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Random random = new Random();
        Scanner scanner = new Scanner(System.in);
        int randomNumber = random.nextInt(100) + 1;
        System.out.println(randomNumber);

        int userGuess = 0;
        int noOfAttempts = 0;
        int score = 0;

        System.out.println("Welcome to the Number Guessing Game!");
        System.out.println("I have selected a random number between 1 and 100.");
        System.out.println("Can you guess what it is?");

        while (true) {
            try {

                System.out.println("Enter your guess");
                userGuess = scanner.nextInt();
                noOfAttempts++;

                if (userGuess < randomNumber) {
                    System.out.println("Too low! Try again.");
                } else if (userGuess > randomNumber) {
                    System.out.println("Too high! Try again.");
                } else {
                    System.out.println("Congratulations! You guessed the correct number: " + randomNumber);
                    System.out.println("You took " + noOfAttempts + " attepmts to guess.");
                    break;
                }
            } catch (Exception e) {
                scanner.next();
                System.out.println("Invalid Input. Please Enter Correct Number");
            }
        }
        if(noOfAttempts <= 2) {
            score = 5;
            System.out.println("Your score is " + score);
        } else if (noOfAttempts <= 5) {
            score = 2;
            System.out.println("Your score is " + score);
        } else {
            score = 0;
            System.out.println("Your score is " + score);
        }
        scanner.close();
    }
}
