package com.internship.gradleapp.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class StudentTest {

    private Student student;

    @BeforeEach
    void setUp() {
        student = new Student(1, "Alice Johnson");
    }

    @Test
    void constructor_ShouldInitializeCorrectly() {
        assertEquals(1, student.getId());
        assertEquals("Alice Johnson", student.getName());
        assertEquals(0, student.getScoreCount());
        assertArrayEquals(new double[0], student.getScores());
    }

    @Test
    void addScore_ShouldIncreaseScoreCount() {
        student.addScore(85.5);
        assertEquals(1, student.getScoreCount());
    }

    @Test
    void addScore_ShouldStoreScore() {
        student.addScore(92.0);
        assertArrayEquals(new double[]{92.0}, student.getScores(), 0.001);
    }

    @Test
    void addScore_ShouldStoreMultipleScores() {
        student.addScore(78.0);
        student.addScore(85.0);
        student.addScore(92.0);
        assertEquals(3, student.getScoreCount());
        assertArrayEquals(new double[]{78.0, 85.0, 92.0}, student.getScores(), 0.001);
    }

    @Test
    void addScore_NegativeScore_ShouldThrowException() {
        assertThrows(IllegalArgumentException.class, () -> student.addScore(-5));
    }

    @Test
    void addScore_ScoreAbove100_ShouldThrowException() {
        assertThrows(IllegalArgumentException.class, () -> student.addScore(105));
    }

    @Test
    void getTotalScore_WithNoScores_ShouldReturnZero() {
        assertEquals(0.0, student.getTotalScore(), 0.001);
    }

    @Test
    void getTotalScore_ShouldReturnCorrectSum() {
        student.addScore(80.0);
        student.addScore(90.0);
        student.addScore(70.0);
        assertEquals(240.0, student.getTotalScore(), 0.001);
    }

    @Test
    void getAverageScore_WithNoScores_ShouldReturnZero() {
        assertEquals(0.0, student.getAverageScore(), 0.001);
    }

    @Test
    void getAverageScore_ShouldReturnCorrectAverage() {
        student.addScore(80.0);
        student.addScore(90.0);
        student.addScore(70.0);
        assertEquals(80.0, student.getAverageScore(), 0.001);
    }

    @Test
    void getGrade_ShouldDelegateToGradeCalculator() {
        student.addScore(95.0);
        assertEquals("A", student.getGrade());
    }

    @Test
    void toString_ShouldReturnFormattedString() {
        student.addScore(85.0);
        String result = student.toString();
        assertTrue(result.contains("1"));
        assertTrue(result.contains("Alice Johnson"));
        assertTrue(result.contains("B"));
    }
}
