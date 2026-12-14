package gr.aueb.cf.ch5;

import java.util.Scanner;

/**
 * Υπολογίζει την δύναμη του base^power με μέθοδο.
 */
public class PowerApp {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int base = 0;
        int power = 0;
        int result = 0;

        System.out.println("Enter the base and the power:");
        base = sc.nextInt();
        power = sc.nextInt();

        result = power(base, power);

        System.out.printf("%d^%d = %d\n", base, power, result);
    }

    /**
     * Calculates a^a
     *
     * @param a     The base.
     * @param b     The exponent.
     * @return      The result of a^a.
     */
    public static int power(int a, int b) {
        int result = 1;

        for (int i = 1; i <= b; i++) {
            result *= a;
        }
        return result;
    }
}
