package gr.aueb.cf.ch5;

import java.util.Scanner;

/**
 * Ορίζουμε τις μεθόδους isEven και isOdd για
 * τον έλεγχο ενός ακεραίου αν είναι άρτιος
 * ή περιττός.
 */
public class EvenOrOdd {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num1 = 0;
        boolean isEven = false;

        isEven = isEven(num1);

        System.out.println(isEven);
    }

    /**
     * Calculates if an int is even or not.
     *
     * @param a     the int to evaluate.
     * @return  true if the param is even, false otherwise.
     */
    public static boolean isEven(int a){
        return a % 2 == 0;
    }

    public static boolean isOdd(int a){
        return !isEven(a);
    }
}
