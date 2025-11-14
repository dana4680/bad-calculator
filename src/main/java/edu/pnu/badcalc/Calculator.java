package edu.pnu.badcalc;

import java.util.*;

public class Calculator {
    private double last;

    public double getLast() {
        return last;
    }

    public void setLast(double last) {
        this.last = last;
    }
    

    public double add(double a, double b) {
        last = a + b ;
        return last;
    }

    public double subtract(double a, double b) {
        last = a - b;
        return last;
    }

    public double multiply(double a, double b) {
        last = a * b;
        return last;
    }

    public double divide(double a, double b) {
        if (b == 0) {
            throw new ArithmeticException("Division by zero ");
        }
        last = a / b;
        return last;
    }

    public long factorial(int n) {
        if (n < 0) {
            throw new  IllegalArgumentException(" Negative not allowed");
        }
        long r = 1;
        for (int i = 1; i <= n ; i++) {
            r *= i;
        }
        return r;
    }

    public double parseAndCompute(String expr) {
        String[] t = expr.trim().split("");
        
        if (t.length !=3){
        throw new  IllegalArgumentException(" Invalid input format (expected : a op b) ");
        }
        double a = Double.parseDouble(t[0]);
        String operation  = t[1];
        double b = Double.parseDouble(t[2]);
        
        switch (operation){
            case "+" :
                return add (a,b);
         case "-" :
                return subtract (a,b);
         case "*" :
                return multiply (a,b);
         case "/" :
                return divide (a,b);
         default :
             throw new  IllegalArgumentException("Unsupported operator:"+operation);
        }
        
}
}