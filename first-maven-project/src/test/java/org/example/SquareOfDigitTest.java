package org.example;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

public class SquareOfDigitTest {
    @ParameterizedTest
    @CsvSource({
            "1, 1",
            "7, -1",
            "10, -1",
            "19, -1",
            "0, 1",
            "16, 8"
    })
    void testCheckMethod(int input, int expected) {
        int actual = squareOfDigit.check(input);
        assertEquals(expected, actual);
    }
}