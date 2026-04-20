package org.example;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class TriangleAreaCalculatorTest {
    @ParameterizedTest
    @CsvSource({"4, 5, 10.0", "3, 5, 7.5", "10, 2, 10.0"})
    void triangleTest (double a, double h, double expected){
     double result = TriangleAreaCalculator.calculateTriangle(a, h);
     assertEquals(expected, result, 0.001);
    }

    @Test
    void illegalArgument (){
        assertThrows( IllegalArgumentException.class,
                () -> TriangleAreaCalculator.calculateTriangle(4, 0));
    }
}
