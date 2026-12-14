package gr.aueb.cf.ch2;

import java.util.Scanner;
/**
 * Ο χρήστης εισάγει την ηλικία του σε έτη (έστω ακέραιος)
 * και το πρόγραμμα επιστρέφει την ηλικία του σε ημέρες , όπου
 * θεωρούμε οτι 1 έτος = 365 ημέρες
 */
public class YearsToDays {
    public static void main(String[] args) {

        //Δήλωση και αρχικοποίηση μεταβλητών
        Scanner sc = new Scanner(System.in);
        int inputAgeInYears = 0;
        int ageInDays = 0;
        final int DAYS_IN_YEAR = 365;

        //Data input
        System.out.println("Εισάγεται την ηλικία σας σε έτη:");
        inputAgeInYears = sc.nextInt();

        //Process
        ageInDays = inputAgeInYears * DAYS_IN_YEAR;

        //Εκτύπωση των αποτελεσμάτων
        System.out.printf("Η ηλικία σε έτη=%d, Ηλικία σε ημέρες=%d\n", inputAgeInYears, ageInDays);

    }
}
