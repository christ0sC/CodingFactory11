package gr.aueb.cf.ch9;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;

/**
 * Demonstrates the usage of java.io package.
 */
public class FileReadersJavaIo {

    public static void main(String[] args) {
        File file = new File("C:/tmp/file.txt");

        try {
            fileReader(file);
            bufferedReader(file);
        }catch (IOException e){
            System.out.println("An error occurred.");
        }

    }
    public static void fileReader(File file) throws IOException {
        try (FileReader fr = new FileReader(file, StandardCharsets.UTF_8 )) {
            int ord = 0;

            while ((ord = fr.read()) != -1) {
                System.out.print((char) ord);
            }
        }catch (IOException e)  {
            System.err.println("An error occurred while reading file: " + e.getMessage());
            throw e;
        }
    }
    public static void bufferedReader(File file) throws IOException {
        try (BufferedReader br = new BufferedReader(new FileReader(file, StandardCharsets.UTF_8))) {
            String line;

            while ((line = br.readLine()) != null) {
                System.out.println(line);
            }
        }catch (IOException e) {
            System.err.println("An error occurred while reading file: " + e.getMessage());
            throw e;
        }
    }
    public static void scannerReader(File file) throws IOException {
        try (Scanner sc = new Scanner(file, StandardCharsets.UTF_8)) {
            while (sc.hasNextLine()) {
                String token = sc.nextLine();
                System.out.println(token);
            }
        }catch (IOException e) {
            System.err.println("An error occurred while reading file: " + e.getMessage());
            throw e;
        }
    }
}
