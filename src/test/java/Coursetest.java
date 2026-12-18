import org.example.Assignment;
import org.example.Course;
import org.example.Gender;
import org.example.Student;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Coursetest {

    @Test
    void testisAssignmentWeightValid_lessThan100() {
        Course course = new Course();
        course.assignments = new ArrayList<>(List.of(
                new Assignment("HW1", 20.0),
                new Assignment("Final", 50.0)
        ));
        boolean expected = false;
        boolean result = course.isAssignmentWeightValid();
        Assertions.assertEquals(expected, result);
    }

    @Test
    void testisAssignmentWeightValid_empty() {
        Course course = new Course();
        course.assignments = new ArrayList<>();
        boolean expected = false;
        boolean result = course.isAssignmentWeightValid();
        Assertions.assertEquals(expected, result);
    }

    @Test
    void testisAssignmentWeightValid_greaterThan100() {
        Course course = new Course();
        course.assignments = new ArrayList<>(List.of(
                new Assignment("HW1", 60.0),
                new Assignment("Final", 50.0)
        ));
        boolean expected = false;
        boolean result = course.isAssignmentWeightValid();
        Assertions.assertEquals(expected, result);
    }

    @Test
    void testisAssignmentWeightValid_100() {
        Course course = new Course();
        course.assignments = new ArrayList<>(List.of(
                new Assignment("HW1", 25.0),
                new Assignment("Midterm", 35.0),
                new Assignment("Final", 40.0)
        ));
        boolean expected = true;
        boolean result = course.isAssignmentWeightValid();
        Assertions.assertEquals(expected, result);
    }

    private Student createStudent(int index) {
        // Swap Gender.OTHER for whichever enum constant your Gender enum defines (or null)
        return new Student("Student " + index, Gender.Male, null, null, new ArrayList<>());
    }

    @Test
    void testcalcStudentAverage_noRegisteredStudents() {
        Course course = new Course();
        course.registeredStudents = new ArrayList<>();
        int[] expected = new int[0];
        int[] result = course.calcStudentsAverage();
        Assertions.assertArrayEquals(expected, result);
    }

    @Test
    void testcalcStudentAverage_noAssignments() {
        Course course = new Course();
        course.registeredStudents = List.of(createStudent(0), createStudent(1));
        course.assignments = new ArrayList<>();
        int[] expected = new int[]{0, 0};
        int[] result = course.calcStudentsAverage();
        Assertions.assertArrayEquals(expected, result);
    }

    @Test
    void testcalcStudentAverage_nullScoresAndOutOfBounds() {
        Course course = new Course();
        course.registeredStudents = List.of(createStudent(0), createStudent(1), createStudent(2));
        Assignment a1 = new Assignment("Test1", 50);
        a1.weight = 50.0;
        a1.scores = Arrays.asList(80, null);
        Assignment a2 = new Assignment("Test2", 50);
        a2.weight = 50.0;
        a2.scores = Arrays.asList(null, 100, null);
        course.assignments = List.of(a1, a2);
        int[] expected = new int[]{80, 100, 0};
        int[] result = course.calcStudentsAverage();
        Assertions.assertArrayEquals(expected, result);
    }
}
