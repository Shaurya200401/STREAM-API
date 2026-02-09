import java.util.*;
import java.util.stream.*;

public class StreamAPIUseCases {
        public static void main(String[] args) {
                // Shared data
                List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 10, 5, 2, 8, 9, 6);

                // UC2.1: Iterate
                System.out.println("--- UC2.1: Iterate ---");
                numbers.stream().forEach(n -> System.out.print(n + " "));
                System.out.println();

                // UC2.2: Transform
                System.out.println("\n--- UC2.2: Transform ---");
                numbers.stream()
                                .map(n -> n * 2)
                                .forEach(n -> System.out.print(n + " "));
                System.out.println();

                // UC2.3: Collect Results
                System.out.println("\n--- UC2.3: Collect Results ---");
                List<Integer> doubledNumbers = numbers.stream()
                                .map(n -> n * 2)
                                .collect(Collectors.toList());
                System.out.println("Collected: " + doubledNumbers);

                // UC2.4: Filter Even Numbers
                System.out.println("\n--- UC2.4: Filter Even Numbers ---");
                numbers.stream()
                                .filter(n -> n % 2 == 0)
                                .forEach(n -> System.out.print(n + " "));
                System.out.println();

                // UC2.5: Find First Even Number
                System.out.println("\n--- UC2.5: Find First Even Number ---");
                Integer firstEven = numbers.stream()
                                .filter(n -> n % 2 == 0)
                                .findFirst()
                                .orElse(null);
                System.out.println("First Even: " + firstEven);

                // UC2.6: Find Min and Max
                System.out.println("\n--- UC2.6: Find Min and Max ---");
                Integer min = numbers.stream().min(Integer::compareTo).orElse(null);
                Integer max = numbers.stream().max(Integer::compareTo).orElse(null);
                System.out.println("Min: " + min + ", Max: " + max);

                // UC2.7: Sum and Average
                System.out.println("\n--- UC2.7: Sum and Average ---");
                int sum = numbers.stream().mapToInt(Integer::intValue).sum();
                double average = numbers.stream().mapToInt(Integer::intValue).average().orElse(0.0);
                System.out.println("Sum: " + sum + ", Average: " + average);

                // UC2.8: Match
                System.out.println("\n--- UC2.8: Match ---");
                boolean allEven = numbers.stream().allMatch(n -> n % 2 == 0);
                boolean anyEven = numbers.stream().anyMatch(n -> n % 2 == 0);
                System.out.println("All Even: " + allEven + ", Any Even: " + anyEven);

                // UC2.9: Sort Stream
                System.out.println("\n--- UC2.9: Sort Stream ---");
                List<Integer> sortedNumbers = numbers.stream()
                                .sorted()
                                .collect(Collectors.toList());
                System.out.println("Sorted: " + sortedNumbers);
        }
}
