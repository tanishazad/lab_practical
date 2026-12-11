package lab50_51;

import java.util.*;

@FunctionalInterface
interface BonusRule {
    double calculate(double salary);
}

public class Lab50_51 {
    public static void main(String[] args) {
        List<Employee> employees = Arrays.asList(
                new Employee(1, "Tanish", 85000),
                new Employee(2, "Aarav", 62000),
                new Employee(3, "Riya", 95000)
        );

        // 1. Custom Functional Interface with Lambda
        BonusRule bonus = sal -> sal * 0.15;
        System.out.println("15% Bonus on 85,000: " + bonus.calculate(85000));

        // 2. Sorting using Lambda Expression (by Name)
        employees.sort((e1, e2) -> e1.name.compareTo(e2.name));
        System.out.println("\nSorted by Name (Lambda):");
        employees.forEach(System.out::println); // Method Reference

        // 3. Sorting using Method Reference (by Salary)
        employees.sort(Comparator.comparingDouble(Employee::getSalary));
        System.out.println("\nSorted by Salary (Method Reference):");
        employees.forEach(System.out::println);
    }
}