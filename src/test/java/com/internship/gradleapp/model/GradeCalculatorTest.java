package com.internship.gradleapp.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class GradeCalculatorTest {

    @Test
    void calculateGrade_Average90OrMore_ShouldReturnA() {
        assertEquals("A", GradeCalculator.calculateGrade(95));
        assertEquals("A", GradeCalculator.calculateGrade(90));
        assertEquals("A", GradeCalculator.calculateGrade(100));
    }

    @Test
    void calculateGrade_Average80To89_ShouldReturnB() {
        assertEquals("B", GradeCalculator.calculateGrade(85));
        assertEquals("B", GradeCalculator.calculateGrade(80));
        assertEquals("B", GradeCalculator.calculateGrade(89));
    }

    @Test
    void calculateGrade_Average70To79_ShouldReturnC() {
        assertEquals("C", GradeCalculator.calculateGrade(75));
        assertEquals("C", GradeCalculator.calculateGrade(70));
        assertEquals("C", GradeCalculator.calculateGrade(79));
    }

    @Test
    void calculateGrade_Average60To69_ShouldReturnD() {
        assertEquals("D", GradeCalculator.calculateGrade(65));
        assertEquals("D", GradeCalculator.calculateGrade(60));
        assertEquals("D", GradeCalculator.calculateGrade(69));
    }

    @Test
    void calculateGrade_AverageBelow60_ShouldReturnF() {
        assertEquals("F", GradeCalculator.calculateGrade(59));
        assertEquals("F", GradeCalculator.calculateGrade(0));
        assertEquals("F", GradeCalculator.calculateGrade(30));
    }

    @Test
    void calculateGrade_NegativeAverage_ShouldThrowException() {
        assertThrows(IllegalArgumentException.class,
                () -> GradeCalculator.calculateGrade(-1));
    }

    @Test
    void calculateGrade_AverageAbove100_ShouldThrowException() {
        assertThrows(IllegalArgumentException.class,
                () -> GradeCalculator.calculateGrade(101));
    }

    @Test
    void getGradePoint_ShouldReturnCorrectPoints() {
        assertEquals(4.0, GradeCalculator.getGradePoint("A"), 0.001);
        assertEquals(3.0, GradeCalculator.getGradePoint("B"), 0.001);
        assertEquals(2.0, GradeCalculator.getGradePoint("C"), 0.001);
        assertEquals(1.0, GradeCalculator.getGradePoint("D"), 0.001);
        assertEquals(0.0, GradeCalculator.getGradePoint("F"), 0.001);
    }

    @Test
    void getGradePoint_LowercaseGrade_ShouldWork() {
        assertEquals(4.0, GradeCalculator.getGradePoint("a"), 0.001);
    }

    @Test
    void getGradePoint_InvalidGrade_ShouldThrowException() {
        assertThrows(IllegalArgumentException.class,
                () -> GradeCalculator.getGradePoint("X"));
    }

    @Test
    void getGradeRemarks_ShouldReturnCorrectRemarks() {
        assertEquals("Excellent", GradeCalculator.getGradeRemarks("A"));
        assertEquals("Very Good", GradeCalculator.getGradeRemarks("B"));
        assertEquals("Good", GradeCalculator.getGradeRemarks("C"));
        assertEquals("Needs Improvement", GradeCalculator.getGradeRemarks("D"));
        assertEquals("Fail", GradeCalculator.getGradeRemarks("F"));
    }

    @Test
    void isPassing_GradesAtoD_ShouldReturnTrue() {
        assertTrue(GradeCalculator.isPassing("A"));
        assertTrue(GradeCalculator.isPassing("B"));
        assertTrue(GradeCalculator.isPassing("C"));
        assertTrue(GradeCalculator.isPassing("D"));
    }

    @Test
    void isPassing_GradeF_ShouldReturnFalse() {
        assertFalse(GradeCalculator.isPassing("F"));
    }
}
