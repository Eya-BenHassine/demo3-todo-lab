package Lab1.Ex2;

public class Calculator {
    private double a;
    private double b;
    public Calculator() {}
    public double addition(double a, double b) {
       return a+b;
    }
    public double subtraction(double a, double b) {
        return a-b;
    }
    public double multiplication(double a, double b) {
        return a*b;
    }
    public double division(double a, double b) {
        if(b==0){throw new ArithmeticException("Division by zero");}
        return a/b;
    }
}
