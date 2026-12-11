package lab52_55;

import java.util.*;
import java.util.stream.Collectors;

public class Lab52_55 {
    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(10, 15, 20, 25, 30, 15, 40, 20);

        // 1. Traditional Loop Approach
        List<Integer> loopList = new ArrayList<>();
        int loopSum = 0;
        for (int n : numbers) {
            if (!loopList.contains(n) && n > 15) {
                loopList.add(n);
                loopSum += n * 2;
            }
        }
        Collections.sort(loopList);
        System.out.println("Loop Result   -> Filtered: " + loopList + " | Doubled Sum: " + loopSum);

        // 2. Stream API Approach (Intermediate + Terminal Operations)
        List<Integer> streamList = numbers.stream()
                .distinct()                    // Intermediate
                .filter(n -> n > 15)           // Intermediate
                .sorted()                      // Intermediate
                .collect(Collectors.toList()); // Terminal

        int streamSum = numbers.stream()
                .distinct()                    // Intermediate
                .filter(n -> n > 15)           // Intermediate
                .map(n -> n * 2)               // Intermediate
                .reduce(0, Integer::sum);      // Terminal

        System.out.println("Stream Result -> Filtered: " + streamList + " | Doubled Sum: " + streamSum);
    }
}