import java.util.Scanner;
import java.util.Random;

public class GuessNumberApp {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        String choice = "y";

        while (choice.equalsIgnoreCase("y")) {
            int number = random.nextInt(100) + 1;
            int guess = 0;
            int count = 0;

            System.out.println("I'm thinking of a number from 1 to 100.");

            while (guess != number) {
                System.out.print("Enter number: ");

                try {
                    guess = Integer.parseInt(sc.nextLine());
                } catch (NumberFormatException e) {
                    System.out.println("Invalid number. Please enter a whole number.");
                    continue;
                }

                count++;

                if (guess < number) {
                    System.out.println("Too low.");
                } else if (guess > number) {
                    System.out.println("Too high.");
                } else {
                    System.out.println("You got it in " + count + " tries.");
                }
            }

            System.out.print("Continue? (y/n): ");
            choice = sc.nextLine();
        }

        sc.close();
    }
}