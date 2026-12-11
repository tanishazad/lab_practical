package lab08_09;

import java.util.ArrayList;
import java.util.Scanner;

public class Lab08 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<String> courses = new ArrayList<>();

        System.out.print("How many courses do you want to add? ");
        int n = sc.nextInt();
        sc.nextLine();

        // Add
        for (int i = 1; i <= n; i++) {
            System.out.print("Enter course " + i + ": ");
            courses.add(sc.nextLine());
        }
        System.out.println("\nArrayList Elements : " + courses);

        // Search
        System.out.print("Enter course name to search: ");
        String searchKey = sc.nextLine();
        if (courses.contains(searchKey)) {
            System.out.println("Found '" + searchKey + "' at index: " + courses.indexOf(searchKey));
        } else {
            System.out.println("'" + searchKey + "' not found in list.");
        }

        // Remove
        System.out.print("Enter course name to remove: ");
        String removeKey = sc.nextLine();
        if (courses.remove(removeKey)) {
            System.out.println("Removed '" + removeKey + "'. Updated ArrayList: " + courses);
        } else {
            System.out.println("Course not found for removal.");
        }


    }
}