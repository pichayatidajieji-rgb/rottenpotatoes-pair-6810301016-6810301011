package th.ac.cdti.rottenpotatoes.kata;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class StringCalculator {

    public static int add(String numbers) {
        if (numbers.isEmpty()) {
            return 0;
        }
        List<Integer> values = Arrays.stream(numbers.split(",|\n"))
                .map(Integer::parseInt)
                .collect(Collectors.toList());

        List<Integer> negatives = values.stream()
                .filter(n -> n < 0)
                .collect(Collectors.toList());

        if (!negatives.isEmpty()) {
            String message = "negatives not allowed: " + negatives.stream()
                    .map(String::valueOf)
                    .collect(Collectors.joining(", "));
            throw new IllegalArgumentException(message);
        }

        return values.stream().mapToInt(Integer::intValue).sum();
    }
}