package ilusha;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.util.Scanner;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

class MyFilterTest {

    @ParameterizedTest
    @CsvSource({
            "'10-50',        10.0, 50.0",
            "' 2.5 - 8.5 ',  2.5,  8.5",
            "'0-0',          0.0,  0.0",
            "'invalid',      0.0,  999.99",
            "'10-20-30',     0.0,  999.99",
            "'-50',          0.0,  999.99",
            "'10-',          0.0,  999.99"
    })
    void readRange_parsesOrFallsBackToDefault(String rawInput, double expectedMin, double expectedMax) {
        Scanner sc = new Scanner(rawInput + "\n");

        Double[] result = MyFilter.readRange(sc);

        assertNotNull(result);
        assertArrayEquals(new Double[]{expectedMin, expectedMax}, result);
    }
}