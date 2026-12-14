package gr.aueb.cf.ch3;

import java.util.Scanner;

/**
 * Ο χρήστης να εισάγει ένα ποσό για ανάληψη
 * (πολλαπλάσιο του 20) και το πρόγραμμα να αφαιρεί το ποσό απο το υπόλοιπο
 * του λογαριασμού ελέγχοντας 1) όταν το ποσό είναι 0, έξοδος, 2) όταν το ποσό
 * είναι αρνητικό δεν επιτρέπεται ανάληψη, 3) όταν το ποσό δεν
 * είναι πολλαπλάσιο του 20, δεν επιτρέπεται ανάληψη, 4) όταν το ποσό υπερβαίνει
 * το υπόλοιπο πάλι δεν επιτρέπεται ανάληψη.
 */

public class AtmWithdrawal {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        final int EXIT = 0;
        final int EURO20 = 20;
        int balance = 500;
        int amount = 0;

        while (true) {
            System.out.printf("Εισάγετε ποσό ανάληψης (πολλαπλάσιο του %d, %d για έξοδο", EURO20, EXIT);
            amount = sc.nextInt();

            if (amount == EXIT) {
                System.out.println("Επιλέξατε έξοδο...");
                break;
            }
            if (amount < 0) {
                System.out.println("Το ποσό πρέπει να είναι θετικό.");
                continue;
            }
            if (amount % EURO20 != 0){
                System.out.println("Το ποσό πρέπει να είναι πολλαπλάσιο του 20.");
                continue;
            }
            if (amount > balance) {
                System.out.println("Ανεπαρκές υπόλοιπο");
                continue;
            }
            balance -= amount;
            System.out.printf("Ανάληψη %d ευρώ (%d χαρτονομίσματα των %d)\n", amount, amount / EURO20, EURO20);
        }
        System.out.printf("\n Το υπόλοιπο είναι: %d \u20AC", balance);
    }
}
