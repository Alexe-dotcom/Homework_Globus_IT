package org;

public class Calculator {
    public int sum(int a, int b) {
        return a + b;
    }
    public int sum(int a, int b, int c) {
        return a + b + c;
    }
    public int sum(int a, int b, int c, int d) {
        return a + b + c + d;
    }
    public double sum(double a, double b) {
        return a + b;
    }
    public double sum(double a, double b, double c) {
        return a + b + c;
    }
    public double sum(double a, double b, double c, double d) {
        return a + b + c + d;
    }
    public static void main(String[] args) {
        Calculator calc = new Calculator();
        System.out.println(calc.sum(5, 3));
        System.out.println(calc.sum(5.5, 3.3));
        System.out.println("---------------------");
        System.out.println(calc.sum(5, 3, 6));
        System.out.println(calc.sum(5.65, 3.23, 6.54));
        System.out.println("---------------------");
        System.out.println(calc.sum(5, 3, 8, 34));
        System.out.println(calc.sum(5.5, 3.65, 4.54, 4.678));
    }
}