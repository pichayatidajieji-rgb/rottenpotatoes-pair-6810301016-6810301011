package th.ac.cdti.rottenpotatoes.kata;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class StringCalculatorTest {

    @ParameterizedTest
    @CsvSource({
            "'', 0",
            "'1', 1",
            "'1,2', 3",
            "'1,2,3,4', 10",
            "'1\n2,3', 6",
            "'1,2\n3,4', 10",
            "'//;\n1;2', 3",
            "'//.\n2.3', 5",
            "'//|\n4|5\n6', 15",
            "'2,1001', 2",
            "'2,1000', 1002",
            "'1000\n1001,3', 1003",
            "'//;\n1000;1001;2', 1002"
    })
    void sumsNumbersAcrossDelimitersAndIgnoresNumbersAboveThousand(String input, int expected) {
        assertThat(StringCalculator.add(input)).isEqualTo(expected);
    }

    @Test
    void negativesAreRejectedWithTheList() {
        assertThatThrownBy(() -> StringCalculator.add("1,-2,-3"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("negatives not allowed: -2, -3");
    }

    @Test
    void negativesWithCustomDelimiterAreRejected() {
        assertThatThrownBy(() -> StringCalculator.add("//;\n1;-5;2"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("negatives not allowed: -5");
    }
}