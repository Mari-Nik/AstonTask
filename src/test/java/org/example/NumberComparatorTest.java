package org.example;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import static org.testng.Assert.assertEquals;

public class NumberComparatorTest {
    @DataProvider(name = "comparatorData")
    public Object[][] comparatorData() {
        return new Object[][]{
                {5, 3, "5 больше 3"},
                {3, 5, "5 больше 3"},
                {4, 4, "4 равно 4"}
    };
    }

    @Test(dataProvider = "comparatorData")
    public void comparatorTest (int a, int b, String expected) {
        String result = NumberComparator.compareNumber(a, b);
        assertEquals(result, expected);
    }
}
