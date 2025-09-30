package com.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class EdgeCaseTest {
    @Test
    void divideByZeroThrows() {
        Calculator calc = new Calculator();
        Exception ex = assertThrows(IllegalArgumentException.class, () -> calc.divide(1, 0));
        assertTrue(ex.getMessage().contains("zero"));
    }
}
