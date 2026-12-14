package gr.aueb.cf.ch7;

/**
 * s1 θα δείξει σε νέα θέση στο heap, ενώ το
 * 'παλιό string' μένει χωρίς αναφορά (reference)
 * και θα διαγραφεί απο τον garbage collector
 *
 * Επομένως, τα strings είναι immutable (Αμετάβλητα).
 */
public class StrImmutableApp {

    public static void main(String[] args) {
        String s1 = "Coding Factory";
        s1 = "Coding Plus";
    }
}
