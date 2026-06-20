package com.internship.gradleapp.model;

import java.util.Arrays;

public class Student {
    private final int id;
    private final String name;
    private double[] scores;
    private int scoreCount;

    private static final int MAX_SCORES = 10;

    public Student(int id, String name) {
        this.id = id;
        this.name = name;
        this.scores = new double[MAX_SCORES];
        this.scoreCount = 0;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double[] getScores() {
        return Arrays.copyOf(scores, scoreCount);
    }

    public int getScoreCount() {
        return scoreCount;
    }

    public void addScore(double score) {
        if (score < 0 || score > 100) {
            throw new IllegalArgumentException("Score must be between 0 and 100");
        }
        if (scoreCount >= MAX_SCORES) {
            throw new IllegalStateException("Maximum of " + MAX_SCORES + " scores allowed");
        }
        scores[scoreCount++] = score;
    }

    public double getTotalScore() {
        double total = 0;
        for (int i = 0; i < scoreCount; i++) {
            total += scores[i];
        }
        return total;
    }

    public double getAverageScore() {
        if (scoreCount == 0) {
            return 0.0;
        }
        return getTotalScore() / scoreCount;
    }

    public String getGrade() {
        return GradeCalculator.calculateGrade(getAverageScore());
    }

    @Override
    public String toString() {
        return String.format("| %-4d | %-20s | %-8.2f | %-6s |",
                id, name, getAverageScore(), getGrade());
    }
}
