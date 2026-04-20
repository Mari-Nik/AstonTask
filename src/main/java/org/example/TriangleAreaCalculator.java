package org.example;

public class TriangleAreaCalculator {
    public static double calculateTriangle(double a, double h){
        if (a<=0 || h<= 0){
            throw new IllegalArgumentException("Не верные данные");
        }
        double s = 0.5 *a*h;
        return s;
    }

}
