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
    }
}
