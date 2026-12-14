package gr.aueb.cf.ch3;

import java.util.Scanner;
/**
 * Ο χρήστης εισάγει έναν ακέραιο που
 * αναπαριστά θερμοκρασία. Το πρόγραμμα
 * αποφασίζει αν η θερμοκρασία είναι < 0 ή όχι
 * και αποθηκεύει το αποτέλεσμα σε μία μεταβλητή
 * boolean έστω isTempBelowZero.
 */
public class SnowingApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        boolean isRaining = false;
        int temperature = 0;
        boolean isSnowing = false;

        System.out.println("Εισάγεται αν βρέχει (true/false):");
        isRaining = sc.nextBoolean();

        System.out.print("Εισάγεται την θερμοκρασία:");
        temperature = sc.nextInt();

        isSnowing = isRaining && (temperature < 0);

        System.out.println("Χιονίζει:"+ isSnowing);
    }
}
