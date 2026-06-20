package com.internship.gradleapp.service;

import com.internship.gradleapp.model.GradeCalculator;
import com.internship.gradleapp.model.Student;

import java.util.*;

public class StudentService {
    private final List<Student> students;
    private int nextId;

    public StudentService() {
        this.students = new ArrayList<>();
        this.nextId = 1;
    }

    public Student addStudent(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Student name cannot be empty");
        }
        Student student = new Student(nextId++, name.trim());
        students.add(student);
        return student;
    }

    public Student findStudentById(int id) {
        for (Student student : students) {
            if (student.getId() == id) {
                return student;
            }
        }
        return null;
    }

    public boolean addScoreToStudent(int id, double score) {
        Student student = findStudentById(id);
        if (student == null) {
            return false;
        }
        student.addScore(score);
        return true;
    }

    public List<Student> getAllStudents() {
        return new ArrayList<>(students);
    }

    public int getStudentCount() {
        return students.size();
    }

    public double getClassAverage() {
        if (students.isEmpty()) {
            return 0.0;
        }
        double total = 0;
        int count = 0;
        for (Student student : students) {
            if (student.getScoreCount() > 0) {
                total += student.getAverageScore();
                count++;
            }
        }
        return count == 0 ? 0.0 : total / count;
    }

    public Map<String, Integer> getGradeDistribution() {
        Map<String, Integer> distribution = new LinkedHashMap<>();
        distribution.put("A", 0);
        distribution.put("B", 0);
        distribution.put("C", 0);
        distribution.put("D", 0);
        distribution.put("F", 0);

        for (Student student : students) {
            if (student.getScoreCount() > 0) {
                String grade = student.getGrade();
                distribution.merge(grade, 1, Integer::sum);
            }
        }
        return distribution;
    }

    public String getClassSummary() {
        StringBuilder sb = new StringBuilder();
        sb.append("\n==========================================\n");
        sb.append("         CLASS PERFORMANCE SUMMARY        \n");
        sb.append("==========================================\n");
        sb.append(String.format("Total Students: %d\n", getStudentCount()));
        sb.append(String.format("Class Average: %.2f%%\n", getClassAverage()));
        sb.append(String.format("Overall Grade: %s\n",
                GradeCalculator.calculateGrade(getClassAverage())));

        sb.append("\n--- Grade Distribution ---\n");
        Map<String, Integer> distribution = getGradeDistribution();
        for (Map.Entry<String, Integer> entry : distribution.entrySet()) {
            String bar = "=".repeat(entry.getValue());
            sb.append(String.format("Grade %s: %d %s\n",
                    entry.getKey(), entry.getValue(), bar));
        }
        return sb.toString();
    }
}
