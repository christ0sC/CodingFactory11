package gr.aueb.cf.ch3;

import java.util.Scanner;

/**
 * Ο χρήστης εισάγει αριθμητή και παρονομαστή
 * για να εκτελέσει μια διαίρεση.
 *
 * Αν ο παρονομαστής είναι 0 δεν μπορεί να λάβει κατάλληλο
 * μήνυμα και να του δοθεί η ευκαιρία να ξαναπροσπαθήσει.
 *
 * Αν ο αριθμητής ειναι 0 τότε αυτο σημαίνει έξοδος απο το πρόγραμμα.
 */
public class DivisionApp {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int numerator = 0;
        int denominator = 0;
        int result = 0;

        while (true) {

            //Data input & validation
            System.out.print("Εισάγεται τον αριθμητή: ");
            numerator = sc.nextInt();

            if (numerator == 0) {
                System.out.println("Έξοδος απο το πρόγραμμα");
                break;
            }
            System.out.println("Εισάγετε τον παρανομαστή: ");
            denominator = sc.nextInt();

            if (denominator == 0) {
                System.out.println("Ο παρονομαστής δεν πρέπει να είναι 0. Προσπαθήστε ξανα.");
                continue;
            }
            //Process
            result =  numerator / denominator;

            //Εκτύπωση αποτελεσμάτων
            System.out.printf("Το αποτέλεσμα τησ διαίρεσης %d / %d = %d\n", numerator, denominator, result);
        }
    }
}
