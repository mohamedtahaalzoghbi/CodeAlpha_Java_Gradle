package com.internship.gradleapp.service;

import com.internship.gradleapp.model.Student;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.List;
import java.util.Map;

class StudentServiceTest {

    private StudentService service;

    @BeforeEach
    void setUp() {
        service = new StudentService();
    }

    @Test
    void addStudent_ShouldReturnStudentWithId() {
        Student student = service.addStudent("Bob Smith");
        assertNotNull(student);
        assertEquals(1, student.getId());
        assertEquals("Bob Smith", student.getName());
    }

    @Test
    void addStudent_ShouldIncrementId() {
        Student s1 = service.addStudent("Alice");
        Student s2 = service.addStudent("Bob");
        assertEquals(1, s1.getId());
        assertEquals(2, s2.getId());
    }

    @Test
    void addStudent_EmptyName_ShouldThrowException() {
        assertThrows(IllegalArgumentException.class, () -> service.addStudent(""));
    }

    @Test
    void addStudent_NullName_ShouldThrowException() {
        assertThrows(IllegalArgumentException.class, () -> service.addStudent(null));
    }

    @Test
    void addStudent_ShouldTrimWhitespace() {
        Student student = service.addStudent("  Charlie  ");
        assertEquals("Charlie", student.getName());
    }

    @Test
    void findStudentById_ExistingId_ShouldReturnStudent() {
        service.addStudent("Alice");
        Student found = service.findStudentById(1);
        assertNotNull(found);
        assertEquals("Alice", found.getName());
    }

    @Test
    void findStudentById_NonExistingId_ShouldReturnNull() {
        assertNull(service.findStudentById(999));
    }

    @Test
    void addScoreToStudent_ExistingStudent_ShouldReturnTrue() {
        service.addStudent("Alice");
        assertTrue(service.addScoreToStudent(1, 85.0));
    }

    @Test
    void addScoreToStudent_NonExistingStudent_ShouldReturnFalse() {
        assertFalse(service.addScoreToStudent(999, 85.0));
    }

    @Test
    void getAllStudents_Initially_ShouldBeEmpty() {
        assertTrue(service.getAllStudents().isEmpty());
    }

    @Test
    void getAllStudents_AfterAddingStudents_ShouldReturnAll() {
        service.addStudent("Alice");
        service.addStudent("Bob");
        service.addStudent("Charlie");
        assertEquals(3, service.getAllStudents().size());
    }

    @Test
    void getAllStudents_ShouldReturnDefensiveCopy() {
        service.addStudent("Alice");
        List<Student> list1 = service.getAllStudents();
        List<Student> list2 = service.getAllStudents();
        assertNotSame(list1, list2);
    }

    @Test
    void getStudentCount_ShouldReturnCorrectCount() {
        assertEquals(0, service.getStudentCount());
        service.addStudent("Alice");
        assertEquals(1, service.getStudentCount());
        service.addStudent("Bob");
        assertEquals(2, service.getStudentCount());
    }

    @Test
    void getClassAverage_WithNoStudents_ShouldReturnZero() {
        assertEquals(0.0, service.getClassAverage(), 0.001);
    }

    @Test
    void getClassAverage_ShouldReturnCorrectAverage() {
        service.addStudent("Alice");
        service.addStudent("Bob");
        service.addScoreToStudent(1, 80.0);
        service.addScoreToStudent(2, 90.0);
        assertEquals(85.0, service.getClassAverage(), 0.001);
    }

    @Test
    void getGradeDistribution_ShouldReturnCorrectDistribution() {
        service.addStudent("Alice");
        service.addStudent("Bob");
        service.addStudent("Charlie");
        service.addScoreToStudent(1, 95.0);
        service.addScoreToStudent(2, 85.0);
        service.addScoreToStudent(3, 50.0);

        Map<String, Integer> distribution = service.getGradeDistribution();
        assertEquals(1, distribution.get("A").intValue());
        assertEquals(1, distribution.get("B").intValue());
        assertEquals(1, distribution.get("F").intValue());
    }

    @Test
    void getClassSummary_ShouldContainKeyInfo() {
        service.addStudent("Alice");
        service.addScoreToStudent(1, 95.0);
        String summary = service.getClassSummary();
        assertTrue(summary.contains("Total Students: 1"));
        assertTrue(summary.contains("Class Average"));
    }
}
