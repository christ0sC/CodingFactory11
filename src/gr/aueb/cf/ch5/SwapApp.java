package gr.aueb.cf.ch5;

/**
 * Ορίζουμε μία μέθοδο void swap(int a, int b) η
 * οποία έχει στόχο να ανταλλάξει αμοιβαία τις
 * τιμές των α, β. Δηλαδή α -> β και το b -> a.
 */

public class SwapApp {
    public static void main(String[] args) {
        int a = 10;
        int b = 20;

        System.out.printf("Πρίν το swap: a = %d, b = %d\n", a, b);

        swap(a, b);

        System.out.printf("Μετά το swap: a = %d, b = %d\n", a, b);
    }

    /**
     * Swaps the values of a and b.
     *
     * @param a     The first int to swap.
     * @param b     The second int to swap.
     */
    public static void swap(int a, int b) {
        int temp = a;
        a = b;
        b = temp;
    }
}
