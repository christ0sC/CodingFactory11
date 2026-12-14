package gr.aueb.cf.ch2;

import java.util.Scanner;

/**
 * Ο χρήστης δίνει ένα ακέραιο ποσό σε ευρώ και
 * το πρόγραμμα το μετατρέπει σε δολάρια ΗΠΑ με
 * βάση μία ισοτιμία. έστω 1 Ευρώ = 99 USA cents.
 *
 * Για παράδειγμα αν ο χρήστης δώσει 100 ευρώ, τότε
 * τα συνολικά USA cents είναι 9900 και αυτό αντιστοιχεί
 * σε 99 USA Dollars και 0 USA cents
 */

public class EuroToUsdConverter {

    //Δήλωση και αρχικοποίηση μεταβλητών
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        final int USA_CENTS_PER_EURO = 99;
        final int CENTS_PER_DOLLAR = 100;
        int inputEuros = 0;
        int totalUsaCents = 0;
        int usaDollars = 0;
        int usaCents = 0;

        //Data input
        System.out.println("Εισάγεται το ποσό σε ευρώ: ");
        inputEuros = sc.nextInt();

        //Data processing
        totalUsaCents = inputEuros * USA_CENTS_PER_EURO;
        usaDollars = totalUsaCents /  CENTS_PER_DOLLAR;
        usaCents = totalUsaCents %  CENTS_PER_DOLLAR;

        //Εκτύπωση αποτελεσμάτων
        System.out.printf("%d ευρώ %d USA δολάρια και %d USA cents", inputEuros, usaDollars, usaCents);
    }
}
