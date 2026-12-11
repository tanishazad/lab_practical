package lab06_07;

import java.util.Scanner;

public class Lab07 {
    static void checkVotingAge(int age) throws InvalidAgeException {
        if (age < 18) {
            throw new InvalidAgeException("Age " + age + " is not eligible to vote (must be 18+).");
        }
        System.out.println("Age " + age + " is eligible to vote.");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter voter age: ");
        int age = sc.nextInt();

        try {
            checkVotingAge(age);
        } catch (InvalidAgeException e) {
            System.out.println("Caught Custom Exception: " + e.getMessage());
        } finally {
            
        }
    }
}