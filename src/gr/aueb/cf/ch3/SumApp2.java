package gr.aueb.cf.ch3;

import java.util.Scanner;

public class SumApp2 {

    public static void main(String[] args) {

        //Δήλωση και αρχικοποίηση μεταβλητών
        Scanner sc = new Scanner(System.in);
        int num = 0;
        int sum = 0;
        int i = 1;

        //Data input
        System.out.println("Εισάγεται έναν ακέραιο για να υπολογίσετε το άθροισμα");
        num = sc.nextInt();

        //Process
        while (i <= num) {
            sum += i;
            i++;
        }
            //Εκτύπωση αποτελεσμάτων
            System.out.println("To άθροισμα είναι: " + sum);

    }
}
