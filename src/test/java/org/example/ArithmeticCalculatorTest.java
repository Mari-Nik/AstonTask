package org.example;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import static org.testng.Assert.assertEquals;

public class ArithmeticCalculatorTest {
    @DataProvider(name = "addData")
    public Object[][] addData() {
        return new Object[][] {
                {2, 3, 5},
                {0, 7, 7},
                {-2, 5, 3}
        };
    }
    @Test(dataProvider = "addData")
    public void addTest(int a, int b, int expected) {
        int result = ArithmeticCalculator.add(a, b);
        assertEquals(result, expected);
    }

    @DataProvider(name = "subtractData")
    public Object[][] subtractData(){
        return new Object[][]{
                {5, 3, 2},
                {7, 0, 7},
                {3, 5, -2}
        };
    }
    @Test(dataProvider = "subtractData")
    public void subtractTest(int a, int b, int expected) {
        int result = ArithmeticCalculator.subtract(a,b);
        assertEquals(result,expected);
    }

    @DataProvider(name ="multiplyData")
    public Object[][] multiplyData(){
        return new Object[][]{
                {2, 3, 6},
                {0, 5, 0},
                {-2, 4, -8}
        };
    }
    @Test(dataProvider = "multiplyData")
    public void multiplyTest(int a, int b, int expected) {
        int result = ArithmeticCalculator.multiply(a,b);
        assertEquals(result,expected);
    }

    @DataProvider(name ="divideData")
    public Object[][] divideData(){
        return new Object[][]{
                {-6, 3, -2},
                {8, 2, 4},
                {5, 2, 2}
        };
    }
    @Test(dataProvider = "divideData")
    public void divideTest(int a, int b, int expected) {
        int result = ArithmeticCalculator.divide(a,b);
        assertEquals(result,expected);
    }

    @Test(expectedExceptions = IllegalArgumentException.class)
    public void divideByZero() {
        ArithmeticCalculator.divide(4, 0);
    }


}
