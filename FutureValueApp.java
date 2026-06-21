import java.util.Scanner;
import java.text.NumberFormat;

public class FutureValueApp {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Welcome to the Future Value Calculator");
        System.out.println();

        String choice = "y";

        while (choice.equalsIgnoreCase("y")) {
            System.out.print("Enter monthly investment: ");
            double monthlyInvestment = Double.parseDouble(sc.nextLine());

            System.out.print("Enter yearly interest rate: ");
            double interestRate = Double.parseDouble(sc.nextLine());

            System.out.print("Enter number of years: ");
            int years = Integer.parseInt(sc.nextLine());

            double futureValue = calculateFutureValue(
                monthlyInvestment,
                interestRate,
                years
            );

            printFormattedResults(
                monthlyInvestment,
                interestRate,
                years,
                futureValue
            );

            choice = askToContinue(sc);
            System.out.println();
        }

        System.out.println("Bye!");
        sc.close();
    }

    public static double calculateFutureValue(
        double monthlyInvestment,
        double interestRate,
        int years) {

        double monthlyInterestRate = interestRate / 12 / 100;
        int months = years * 12;
        double futureValue = 0;

        for (int i = 1; i <= months; i++) {
            futureValue =
                (futureValue + monthlyInvestment)
                * (1 + monthlyInterestRate);
        }

        return futureValue;
    }

    public static void printFormattedResults(
        double monthlyInvestment,
        double interestRate,
        int years,
        double futureValue) {

        NumberFormat currency =
            NumberFormat.getCurrencyInstance();

        NumberFormat percent =
            NumberFormat.getPercentInstance();

        percent.setMinimumFractionDigits(1);

        System.out.println();
        System.out.println(
            "Monthly investment:   "
            + currency.format(monthlyInvestment));

        System.out.println(
            "Yearly interest rate: "
            + percent.format(interestRate / 100));

        System.out.println(
            "Number of years:      "
            + years);

        System.out.println(
            "Future value:         "
            + currency.format(futureValue));

        System.out.println();
    }

    public static String askToContinue(Scanner sc) {
        System.out.print("Continue? (y/n): ");
        String choice = sc.nextLine();
        return choice;
    }
}