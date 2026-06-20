package com.internship.gradleapp.model;

public final class GradeCalculator {

    private GradeCalculator() {
        throw new UnsupportedOperationException("Utility class cannot be instantiated");
    }

    public static String calculateGrade(double average) {
        if (average < 0 || average > 100) {
            throw new IllegalArgumentException("Average must be between 0 and 100");
        }
        if (average >= 90) return "A";
        if (average >= 80) return "B";
        if (average >= 70) return "C";
        if (average >= 60) return "D";
        return "F";
    }

    public static double getGradePoint(String grade) {
        return switch (grade.toUpperCase()) {
            case "A" -> 4.0;
            case "B" -> 3.0;
            case "C" -> 2.0;
            case "D" -> 1.0;
            case "F" -> 0.0;
            default -> throw new IllegalArgumentException("Invalid grade: " + grade);
        };
    }

    public static String getGradeRemarks(String grade) {
        return switch (grade.toUpperCase()) {
            case "A" -> "Excellent";
            case "B" -> "Very Good";
            case "C" -> "Good";
            case "D" -> "Needs Improvement";
            case "F" -> "Fail";
            default -> throw new IllegalArgumentException("Invalid grade: " + grade);
        };
    }

    public static boolean isPassing(String grade) {
        return !grade.equalsIgnoreCase("F");
    }
}
