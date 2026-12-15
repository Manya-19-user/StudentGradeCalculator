
package com.aba.grade;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class GradeCalculatorTest {

    GradeCalculator calculator = new GradeCalculator();

    @Test
    public void testCalculateTotal() {
        int[] marks = {85, 90, 78, 88, 92};
        assertEquals(433, calculator.calculateTotal(marks));
    }

    @Test
    public void testCalculatePercentage() {
        assertEquals(86.6, calculator.calculatePercentage(433, 5), 0.01);
    }

    @Test
    public void testCalculateGrade() {
        assertEquals("A", calculator.calculateGrade(86.6));
    }

    @Test
    public void testPassResult() {
        int[] marks = {85, 90, 78, 88, 92};
        assertEquals("PASS", calculator.calculateResult(marks));
    }

    @Test
    public void testFailResult() {
        int[] marks = {85, 90, 30, 88, 92};
        assertEquals("FAIL", calculator.calculateResult(marks));
    }
}
