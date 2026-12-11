package lab04_05;

import java.util.Scanner;

public class Lab04_05 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first string: ");
        String str1 = sc.nextLine();

        System.out.print("Enter second string: ");
        String str2 = sc.nextLine();

        // 1. concat()
        String fullName = str1.concat(" ").concat(str2);
        System.out.println("\nConcatenated String : " + fullName);

        // 2. length()
        System.out.println("Length of String    : " + fullName.length());

        // 3. substring()
        System.out.print("Enter start index for substring (0 to " + (fullName.length() - 1) + "): ");
        int start = sc.nextInt();

        System.out.print("Enter end index for substring (" + start + " to " + fullName.length() + "): ");
        int end = sc.nextInt();

        if (start >= 0 && end <= fullName.length() && start <= end) {
            System.out.println("Substring (" + start + ", " + end + ") : " + fullName.substring(start, end));
            System.out.println("Substring from " + start + "  : " + fullName.substring(start));
        } else {
            System.out.println("Invalid substring indices entered.");
        }

     
    }
}