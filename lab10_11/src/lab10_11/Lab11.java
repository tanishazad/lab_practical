package lab10_11;

import java.util.HashMap;
import java.util.Scanner;
import java.util.TreeMap;

public class Lab11 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        HashMap<Integer, String> hashMap = new HashMap<>();

        System.out.print("How many student entries to add? ");
        int n = sc.nextInt();

        for (int i = 1; i <= n; i++) {
            System.out.print("Enter Roll No " + i + ": ");
            int roll = sc.nextInt();
            sc.nextLine();
            System.out.print("Enter Name " + i + ": ");
            String name = sc.nextLine();
            hashMap.put(roll, name);
        }

        System.out.println("\nHashMap (Key-Value)     : " + hashMap);

        System.out.print("Enter a Roll No to remove: ");
        int removeRoll = sc.nextInt();
        hashMap.remove(removeRoll);

        TreeMap<Integer, String> treeMap = new TreeMap<>(hashMap);
        System.out.println("TreeMap (Sorted by Key) : " + treeMap);

    }
}