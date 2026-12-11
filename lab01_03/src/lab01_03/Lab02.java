package lab01_03;

import java.util.Scanner;

public class Lab02 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("=== Lab 02: Java Operators ===");
        System.out.print("Enter first integer (a): ");
        int a = sc.nextInt();

        System.out.print("Enter second integer (b): ");
        int b = sc.nextInt();

        // Arithmetic Operators
        System.out.println("\nAddition (a + b)       : " + (a + b));
        System.out.println("Subtraction (a - b)    : " + (a - b));
        System.out.println("Multiplication (a * b) : " + (a * b));
        if (b != 0) {
            System.out.println("Division (a / b)       : " + (a / b));
            System.out.println("Modulus (a % b)        : " + (a % b));
        } else {
            System.out.println("Division/Modulus       : Undefined (b is 0)");
        }

        // Relational & Logical Operators
        boolean condition = (a > b) && (b > 0);
        System.out.println("(a > b) && (b > 0)     : " + condition);

        // Ternary Operator
        String max = (a > b) ? "a is greater" : (b > a) ? "b is greater" : "Both are equal";
        System.out.println("Ternary Result         : " + max);

    }
}