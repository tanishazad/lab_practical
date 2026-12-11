package lab10_11;

import java.util.HashSet;
import java.util.Scanner;
import java.util.TreeSet;

public class Lab10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        HashSet<String> hashSet = new HashSet<>();

        System.out.print("How many city names to enter (try entering a duplicate)? ");
        int n = sc.nextInt();
        sc.nextLine();

        for (int i = 1; i <= n; i++) {
            System.out.print("Enter city " + i + ": ");
            hashSet.add(sc.nextLine());
        }

        System.out.println("\nHashSet (Unordered, Unique) : " + hashSet);

        TreeSet<String> treeSet = new TreeSet<>(hashSet);
        System.out.println("TreeSet (Sorted, Unique)    : " + treeSet);

   
    }
}