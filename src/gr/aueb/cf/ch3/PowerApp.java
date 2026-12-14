package gr.aueb.cf.ch3;

import java.util.Scanner;
/**
 * Υπολογίζει το base^power. Ο χρήστης εισάγει
 * το base και το power και το πρόγραμμα υπολογίζει
 * το base^power και εκτυπώνει το αποτέλεσμα.
 */
public class PowerApp {

    public static void main(String[] args) {

        //Variable definition
        Scanner sc = new Scanner(System.in);
        int inputBase = 0;
        int inputPower = 0;
        int i = 1;
        int result = 1;

        //Data input
        System.out.println("Enter base:");
        inputBase = sc.nextInt();
        System.out.println("Enter power:");
        inputPower = sc.nextInt();

        //Data process
        while (i <= inputPower) {
            result *= inputBase;
            i++;
        }
        //Data output
        System.out.printf("%d^%d = %,d ", inputBase, inputPower, result);
    }
}
