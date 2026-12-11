package lab06_07;

import java.util.Scanner;

public class Lab06 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter numerator: ");
        int num = sc.nextInt();

        System.out.print("Enter denominator (enter 0 to trigger exception): ");
        int den = sc.nextInt();

        try {
            int result = num / den;
            System.out.println("Division Result: " + result);
        } catch (ArithmeticException e) {
            System.out.println("Caught Exception: Cannot divide by zero (" + e.getMessage() + ")");
        } finally {
            System.out.println("Finally block always executes for resource cleanup.");
         
        }
    }
}