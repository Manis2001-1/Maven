package com.example;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

class CalculatorTest {

    private final Calculator calc = new Calculator();

    @ParameterizedTest(name = "{0} + {1} = {2}")
    @CsvSource({
        "1, 1, 2",
        "5, 7, 12",
        "-3, 3, 0",
        "-4, -6, -10"
    })
    void testAdd(int a, int b, int expected) {
        assertEquals(expected, calc.add(a, b));
    }

    @ParameterizedTest(name = "{0} - {1} = {2}")
    @CsvSource({
        "10, 7, 3",
        "0, 5, -5",
        "-3, -3, 0"
    })
    void testSubtract(int a, int b, int expected) {
        assertEquals(expected, calc.subtract(a, b));
    }

    @Test
    @DisplayName("Multiply: 6 * 7 = 42")
    void testMultiply() {
        assertEquals(42, calc.multiply(6, 7));
    }

    @Test
    void testDivide() {
        assertEquals(2.5, calc.divide(5, 2), 1e-9);
    }
}
