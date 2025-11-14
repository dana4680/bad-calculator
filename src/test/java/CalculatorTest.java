/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
import org.junit.Test;
import static org.junit.Assert.*;
import edu.pnu.badcalc.Calculator;

/**
 *
 * @author mayss
 */

    
public class CalculatorTest {

    @Test
    public void testAdd() {
        Calculator c = new Calculator();
        double result = c.add(5, 3);
        assertEquals(8.0, result, 0.0001);
    }

    @Test
    public void testSubtract() {
        Calculator c = new Calculator();
        double result = c.subtract(10, 3);
        assertEquals(7.0, result, 0.0001);
    }

    @Test
    public void testMultiply() {
        Calculator c = new Calculator();
        double result = c.multiply(2, 4);
        assertEquals(8.0, result, 0.0001);
    }

    @Test
    public void testDivide() {
        Calculator c = new Calculator();
        double result = c.divide(10, 2);
        assertEquals(5.0, result, 0.0001);
    }

    @Test(expected = ArithmeticException.class)
    public void testDivideByZero() {
        Calculator c = new Calculator();
        c.divide(5, 0);
    }

    @Test
    public void testFactorial() {
        Calculator c = new Calculator();
        long result = c.factorial(5);
        assertEquals(120, result);
    }
}

