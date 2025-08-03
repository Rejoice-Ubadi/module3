import java.util.Scanner;

public class AverageWithholding {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Get income for each week
        System.out.print("Enter income for week 1: ");
        double week1 = input.nextDouble();

        System.out.print("Enter income for week 2: ");
        double week2 = input.nextDouble();

        System.out.print("Enter income for week 3: ");
        double week3 = input.nextDouble();

        System.out.print("Enter income for week 4: ");
        double week4 = input.nextDouble();

        // Work out the average income
        double total = week1 + week2 + week3 + week4;
        double average = total / 4;

        // Decide the tax rate
        double taxRate;
        if (average < 500) {
            taxRate = 0.10;
        } else if (average < 1500) {
            taxRate = 0.15;
        } else if (average < 2500) {
            taxRate = 0.20;
        } else {
            taxRate = 0.30;
        }

        // Work out how much tax is taken out
        double withholding = average * taxRate;

        // Show the results
        System.out.println();
        System.out.println("Weekly average income: $" + average);
        System.out.println("Tax rate: " + (taxRate * 100) + "%");
        System.out.println("Weekly average withholding: $" + withholding);
    }
}
