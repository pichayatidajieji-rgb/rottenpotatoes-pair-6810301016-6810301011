package th.ac.cdti.rottenpotatoes.kata;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class StringCalculatorTest {

    @ParameterizedTest
    @CsvSource({
            "'', 0",
            "'1', 1",
            "'1,2', 3",
            "'1,2,3,4', 10",
            "'1\n2,3', 6",
            "'1,2\n3,4', 10"
    })
    void sumsNumbersWithCommaAndNewlineDelimiters(String input, int expected) {
        assertThat(StringCalculator.add(input)).isEqualTo(expected);
    }

    @Test
    void negativesAreRejectedWithTheList() {
        assertThatThrownBy(() -> StringCalculator.add("1,-2,-3"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("negatives not allowed: -2, -3");
    }
}