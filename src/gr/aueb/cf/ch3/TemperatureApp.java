package gr.aueb.cf.ch3;

import java.util.Scanner;
/**
 * Ο χρήστης εισάγει έναν ακέραιο που
 * αναπαριστά θερμοκρασία. Το πρόγραμμα
 * αποφασίζει αν η θερμοκρασία ειναι < 0 ή όχι
 * και αποθηκεύει το αποτέλεσμα σε μία μεταβλητή
 * boolean έστω isTempBelowZero
 */

public class TemperatureApp {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int temperature = 0;
        boolean isTempBelowZero = false;

        System.out.println("Εισάγεται την θερμοκρασία (ακέραια τιμή)");
        temperature = sc.nextInt();

        isTempBelowZero = temperature < 0;

        System.out.println("Η θερμοκρασία είναι κάτω απο το μηδέν:" + isTempBelowZero);
    }
}
