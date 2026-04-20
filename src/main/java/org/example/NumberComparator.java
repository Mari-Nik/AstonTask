package org.example;

public class NumberComparator {
    public static String compareNumber(int a, int b){
        if (a>b){
            return (a + " больше " + b);
        } else if (a<b) {
            return (b + " больше " + a);
        } else {
            return (a + " равно " + b);
        }
    }
}
