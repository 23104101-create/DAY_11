
import java.util.Scanner;

public class Main {

    // Electricity slab rates
    static final double RATE1 = 1.50;
    static final double RATE2 = 2.50;
    static final double RATE3 = 4.00;
    static final double RATE4 = 6.00;

    // Calculate electricity charge
    static double calculateBill(int units) {

        double amount;

        if (units < 0) {
            throw new IllegalArgumentException("Units cannot be negative");
        }
        else if (units <= 100) {
            amount = units * RATE1;
        }
        else if (units <= 200) {
            amount = (100 * RATE1)
                    + (units - 100) * RATE2;
        }
        else if (units <= 400) {
            amount = (100 * RATE1)
                    + (100 * RATE2)
                    + (units - 200) * RATE3;
        }
        else {
            amount = (100 * RATE1)
                    + (100 * RATE2)
                    + (200 * RATE3)
                    + (units - 400) * RATE4;
        }

        return amount;
    }

    // Switch expression for consumer category
    static double getFixedCharge(String category) {

        return switch (category.toLowerCase()) {

            case "domestic" -> 50.0;

            case "commercial" -> 150.0;

            case "industrial" -> 500.0;

            default -> throw new IllegalArgumentException(
                    "Invalid consumer category");
        };
    }

    // Calculate final bill
    static double finalBill(int units, String category,
                            boolean late, boolean online) {

        double energyCharge = calculateBill(units);

        double fixedCharge = getFixedCharge(category);

        double subtotal = energyCharge + fixedCharge;

        double surcharge = late ? subtotal * 0.05 : 0;

        double rebate = online ? subtotal * 0.02 : 0;

        // Operator precedence
        double total = (subtotal + surcharge) - rebate;

        return total;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("UTILITY BILLING CALCULATOR");

        System.out.print("Enter consumer category: ");
        String category = sc.nextLine().trim();

        System.out.print("Late payment? (true/false): ");
        boolean late = sc.nextBoolean();

        System.out.print("Online payment? (true/false): ");
        boolean online = sc.nextBoolean();

        // do-while loop for meter readings
        int units;

        do {

            System.out.print("\nEnter units (0 to stop): ");
            units = sc.nextInt();

            if (units < 0) {
                System.out.println("Invalid units!");
            }
            else if (units > 0) {

                double bill = finalBill(
                        units, category, late, online);

                System.out.printf(
                        "Total Bill: Rs. %.2f%n", bill);
            }

        } while (units != 0);

        // for loop - 12 month statement
        int[] monthlyUnits = {
            85, 100, 101, 150, 200, 201,
            250, 300, 400, 401, 450, 500
        };

        System.out.println("\n12 MONTH BILL STATEMENT");

        double annualTotal = 0;

        for (int i = 0; i < 12; i++) {

            double bill = finalBill(
                    monthlyUnits[i], category, late, online);

            annualTotal += bill;

            System.out.printf(
                    "Month %d | Units: %d | Bill: Rs. %.2f%n",
                    i + 1, monthlyUnits[i], bill);
        }

        System.out.printf(
                "Annual Total: Rs. %.2f%n", annualTotal);

        // Primitive casting demonstration
        System.out.println("\nPRIMITIVE CASTING");

        // Integer division
        int a = 5;
        int b = 2;

        System.out.println("Integer division: " + (a / b));

        double result = (double) a / b;

        System.out.println("Correct division: " + result);

        // Integer overflow
        int x = 2000000000;
        int y = 1000000000;

        int overflow = x + y;

        System.out.println("Integer overflow: " + overflow);

        // Correct handling using long
        long safe = (long) x + y;

        System.out.println("Safe result: " + safe);

        // Double to int conversion
        double value = 99.99;

        int converted = (int) value;

        System.out.println("Double to int: " + converted);

        sc.close();
    }
}
