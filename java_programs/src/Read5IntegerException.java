import java.io.File;
import java.io.FileNotFoundException;
import java.util.InputMismatchException;
import java.util.NoSuchElementException;
import java.util.Scanner;

public class Read5IntegerException {
    public static void main(String[] args) {
        try {
            Scanner sc = new Scanner(new File("numbers.txt"));

            int a = sc.nextInt();
            int b = sc.nextInt();
            int c = sc.nextInt();
            int d = sc.nextInt();
            int e = sc.nextInt();

            int sum = a + b + c + d + e;
            System.out.println("Sum = " + sum);

            sc.close();

        } catch (InputMismatchException ime) {
            System.out.println("Invalid input: please enter integers only.");
        } catch (NoSuchElementException nse) {
            System.out.println("Input exhausted before reading all values.");
        } catch (IllegalStateException ise) {
            System.out.println("Scanner is closed unexpectedly.");
        } catch (FileNotFoundException fnfe) {
            System.out.println("File not found: numbers.txt");
        } catch (Exception e) {
            System.out.println("Unexpected error: " + e);
        }
    }
}
