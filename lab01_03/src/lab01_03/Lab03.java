package lab01_03;

import java.util.Scanner;

public class Lab03 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("=== Lab 03: Input / Output Operations ===");
        System.out.print("Enter your name: ");
        String name = sc.nextLine();

        System.out.print("Enter marks in Subject 1: ");
        double m1 = sc.nextDouble();

        System.out.print("Enter marks in Subject 2: ");
        double m2 = sc.nextDouble();

        double total = m1 + m2;
        double average = total / 2.0;

        System.out.println("\n--- Result ---");
        System.out.println("Name    : " + name);
        System.out.printf("Total   : %.2f%n", total);
        System.out.printf("Average : %.2f%n", average);

        
    }
}
