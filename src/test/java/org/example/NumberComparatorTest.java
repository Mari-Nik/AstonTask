package org.example;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class NumberComparatorTest {

    @ParameterizedTest
    @CsvSource({"5, 3, '5 больше 3'", "3, 5, '5 больше 3'", "4, 4, '4 равно 4'"})
    void comparatorTest (int a, int b, String expected){
        String result = NumberComparator.compareNumber(a, b);
        assertEquals(expected, result);
    }
}
