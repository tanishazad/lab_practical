package lab08_09;

import java.util.LinkedList;
import java.util.Scanner;

public class Lab09 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        LinkedList<Integer> list = new LinkedList<>();

        System.out.print("Enter an element to add normally: ");
        list.add(sc.nextInt());

        System.out.print("Enter an element to add at FIRST position: ");
        list.addFirst(sc.nextInt());

        System.out.print("Enter an element to add at LAST position: ");
        list.addLast(sc.nextInt());

        System.out.print("Enter one more element to add at LAST position: ");
        list.addLast(sc.nextInt());

        System.out.println("\nLinkedList Elements        : " + list);

        list.removeFirst();
        list.removeLast();
        System.out.println("After First & Last Removal : " + list);
        System.out.println("Current First Element      : " + list.peekFirst());

      
    }
}