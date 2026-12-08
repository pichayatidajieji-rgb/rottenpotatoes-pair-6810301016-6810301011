package th.ac.cdti.rottenpotatoes.kata;

import java.util.Arrays;
import java.util.List;
import java.util.regex.Pattern;

public class StringCalculator {

    private static final int MAX_ALLOWED_NUMBER = 1000;

    public static int add(String numbers) {
        if (numbers.isEmpty()) {
            return 0;
        }

        ParsedInput parsed = parseInput(numbers);
        List<Integer> values = Arrays.stream(parsed.numbersPart().split(parsed.delimiterPattern()))
                .map(Integer::parseInt)
                .toList();

        List<Integer> negatives = values.stream()
                .filter(n -> n < 0)
                .toList();

        if (!negatives.isEmpty()) {
            String message = "negatives not allowed: " + negatives.stream()
                    .map(String::valueOf)
                    .reduce((a, b) -> a + ", " + b)
                    .orElse("");
            throw new IllegalArgumentException(message);
        }

        return values.stream()
                .filter(n -> n <= MAX_ALLOWED_NUMBER)
                .mapToInt(Integer::intValue)
                .sum();
    }

    private static ParsedInput parseInput(String numbers) {
        if (numbers.startsWith("//")) {
            int newlineIndex = numbers.indexOf('\n');
            String customDelimiter = numbers.substring(2, newlineIndex);
            String remaining = numbers.substring(newlineIndex + 1);
            String pattern = Pattern.quote(customDelimiter) + "|,|\n";
            return new ParsedInput(remaining, pattern);
        }
        return new ParsedInput(numbers, ",|\n");
    }

    private record ParsedInput(String numbersPart, String delimiterPattern) {
    }
}