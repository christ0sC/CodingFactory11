package gr.aueb.cf.ch5;

import java.util.Scanner;

/**
 * Ο χρήστης εισάγει τις τρείς πλευρές του τριγώνου
 * και το πρόγραμμα αποφασίζει αν το τρίγωνο είναι ορθογώνιο.
 */

public class RightTriangle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        final double EPSILON = 0.000005;
        double a = 0;
        double b = 0;
        double c = 0;
        boolean isRight =  false;

        System.out.println("Εισάγετε τις τρείς πλευρές του τριγώνου (ξεκινώντας απο την υποτίνουσα)");
        a = sc.nextDouble();
        b = sc.nextDouble();
        c = sc.nextDouble();

        isRight = Math.abs(a * a - b * b + c * c) < EPSILON;

        System.out.println("Το τρίγωνο είναι ορθογώνιο: " + isRight);
    }
}
