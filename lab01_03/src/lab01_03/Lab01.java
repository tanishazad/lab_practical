package lab01_03;

import java.util.Scanner;

public class Lab01 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("=== Lab 01: Basic Java Structure & Data Types ===");
        System.out.print("Enter Student Name (String) : ");
        String studentName = sc.nextLine();

        System.out.print("Enter Roll Number (int)     : ");
        int rollNo = sc.nextInt();

        System.out.print("Enter CGPA (double)         : ");
        double cgpa = sc.nextDouble();

        System.out.print("Enter Grade (char)          : ");
        char grade = sc.next().charAt(0);

        System.out.print("Is Active (true/false)      : ");
        boolean isActive = sc.nextBoolean();

        System.out.println("\n--- Entered Details ---");
        System.out.println("Student Name : " + studentName);
        System.out.println("Roll Number  : " + rollNo);
        System.out.println("CGPA         : " + cgpa);
        System.out.println("Grade        : " + grade);
        System.out.println("Active       : " + isActive);

  
    }
}