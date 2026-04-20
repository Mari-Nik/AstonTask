package org.example;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;


public class FactorialCalculatorTest {

    @ParameterizedTest
    @CsvSource({"0, 1" , "1, 1",  "3, 6", "5, 120"})
    void factorialTest(int number, int expected){
        int result = FactorialCalculator.factorial (number);
        assertEquals(expected, result);
    }
    @Test
    void negativeNumber (){
        assertThrows( IllegalArgumentException.class,
                () -> FactorialCalculator.factorial(-1));
    }
}
