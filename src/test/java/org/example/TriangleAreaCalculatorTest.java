package org.example;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import static org.testng.Assert.assertEquals;

public class TriangleAreaCalculatorTest {

    @DataProvider(name = "triangleArea")
    public Object [][] triangleArea() {
        return new Object[][] {
                {4, 5, 10.0},
                {3, 5, 7.5},
                {10, 2, 10.0}
        };

    }

    @Test(dataProvider = "triangleArea")
    public void triangleTest (double a, double h, double expected) {
        double result = TriangleAreaCalculator.calculateTriangle(a, h);
        assertEquals(result, expected, 0.001);
    }

    @Test(expectedExceptions = IllegalArgumentException.class)
    public void shouldThrowExceptionWhenHeightIsZero(){
        TriangleAreaCalculator.calculateTriangle(4, 0);
    }

}
