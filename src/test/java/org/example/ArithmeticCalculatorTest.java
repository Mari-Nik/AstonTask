package org.example;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class ArithmeticCalculatorTest {

    @ParameterizedTest
    @CsvSource ({"2, 3, 5", "0, 7, 7", "-2, 5, 3"})
    void addTest (int a, int b, int expected){
        int result = ArithmeticCalculator.add(a, b);
        assertEquals(expected, result);
    }

    @ParameterizedTest
    @CsvSource ({"5, 3, 2", "7, 0, 7", "3, 5, -2"})
    void subtractTest (int a, int b, int expected) {
        int result = ArithmeticCalculator.subtract(a, b);
        assertEquals(expected, result);
    }

    @ParameterizedTest
    @CsvSource ({"2, 3, 6", "0, 5, 0", "-2, 4, -8"})
    void multiplyTest (int a, int b, int expected) {
        int result = ArithmeticCalculator.multiply(a, b);
        assertEquals(expected, result);
    }

    @ParameterizedTest
    @CsvSource ({"6, 3, 2", "8, 2, 4", "5, 2, 2"})
    void divideTest (int a, int b, int expected) {
        int result = ArithmeticCalculator.divide(a, b);
        assertEquals(expected, result);
    }

    @Test
    void divideByZero (){
        assertThrows( IllegalArgumentException.class,
                () -> ArithmeticCalculator.divide(4, 0));
    }
}
