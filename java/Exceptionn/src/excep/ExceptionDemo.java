package excep;

import java.util.InputMismatchException;
import java.util.Scanner;

public class ExceptionDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Enter the first number: ");
            int m = sc.nextInt();

            System.out.print("Enter the second number: ");
            int n = sc.nextInt();

            int ans = m / n;
            System.out.println("The result is: " + ans);

        } catch (ArithmeticException e) {
            System.out.println("Error: Cannot divide by zero.");
        } catch (InputMismatchException e) {
            System.out.println("Error: Please enter valid integers.");
        } finally {
            sc.close();
            System.out.println("Finally block executed.");
        }

        System.out.println("Outside the try-catch-finally block.");
    }
}
