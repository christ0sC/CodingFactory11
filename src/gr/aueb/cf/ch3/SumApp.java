package gr.aueb.cf.ch3;

public class SumApp {

    public static void main(String[] args) {

        int i = 1;
        int sum = 0;

        while (i <= 10) {
            sum += i;       // sum = sum + i
            i++;
        }
        System.out.println("Το άθροισμα είναι :" + sum);
    }
}
