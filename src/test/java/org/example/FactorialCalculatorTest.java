package org.example;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import static org.testng.Assert.assertEquals;

public class FactorialCalculatorTest {

    @DataProvider(name = "factorialData")
    public Object[][] factorialData() {
        return new Object[][]{
                {0, 1},
                {1, 1},
                {3, 6},
                {5, 120}
        };
    }

    @Test(dataProvider = "factorialData")
    public void factorialTest(int number, int expected) {
        int result = FactorialCalculator.factorial(number);
        assertEquals(result, expected);
    }

    @Test(expectedExceptions = IllegalArgumentException.class)
    public void negativeNumber() {
        FactorialCalculator.factorial(-1);
    }
}
