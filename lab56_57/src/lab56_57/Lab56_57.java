package lab56_57;

import java.util.*;
import java.util.stream.Collectors;

public class Lab56_57 {
    public static void main(String[] args) {
        List<Staff> staffList = Arrays.asList(
                new Staff("Tanish", "Engineering", 95000),
                new Staff("Riya", "Engineering", 88000),
                new Staff("Kabir", "HR", 55000),
                new Staff("Meera", "HR", 60000),
                new Staff("Aarav", "Sales", 72000)
        );

        // 1. Grouping by Department
        Map<String, List<Staff>> grouped = staffList.stream()
                .collect(Collectors.groupingBy(Staff::getDept));
        System.out.println("Grouped by Dept   : " + grouped);

        // 2. Counting per Department
        Map<String, Long> countByDept = staffList.stream()
                .collect(Collectors.groupingBy(Staff::getDept, Collectors.counting()));
        System.out.println("Count per Dept    : " + countByDept);

        // 3. Partitioning by Salary >= 75,000
        Map<Boolean, List<Staff>> partitioned = staffList.stream()
                .collect(Collectors.partitioningBy(s -> s.getSalary() >= 75000));
        System.out.println("Partitioned (75k+): " + partitioned);

        // 4. Summarizing Salary Statistics
        DoubleSummaryStatistics stats = staffList.stream()
                .collect(Collectors.summarizingDouble(Staff::getSalary));
        System.out.printf("Salary Summary -> Count: %d | Min: %.2f | Max: %.2f | Avg: %.2f | Sum: %.2f%n",
                stats.getCount(), stats.getMin(), stats.getMax(), stats.getAverage(), stats.getSum());
    }
}