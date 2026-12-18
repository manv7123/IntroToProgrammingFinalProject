import org.example.Assignment;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Assignmenttest {

    @Test
    void testCalcAssignmentAvg_emptyScores() {
        Assignment assignment = new Assignment("test1", 10);
        assignment.scores = new ArrayList<>();
        double expected = 0.0;
        double result = assignment.calcAssignmentAvg();
        Assertions.assertEquals(expected, result);
    }

    @Test
    void testCalcAssignmentAvg_allNullScores() {
        Assignment assignment = new Assignment("test1", 10);
        assignment.scores = Arrays.asList(null, null);
        double expected = 0.0;
        double result = assignment.calcAssignmentAvg();
        Assertions.assertEquals(expected, result);
    }

    @Test
    void testCalcAssignmentAvg_decimalWithNulls() {
        Assignment assignment = new Assignment("test1", 10);
        assignment.scores = Arrays.asList(80, null, 81, null);
        double expected = 80.5;
        double result = assignment.calcAssignmentAvg();
        Assertions.assertEquals(expected, result);
    }

    @Test
    void testCalcAssignmentAvg_normal() {
        Assignment assignment = new Assignment("test1", 10);
        assignment.scores = Arrays.asList(80, 90, 100);
        double expected = 90.0;
        double result = assignment.calcAssignmentAvg();
        Assertions.assertEquals(expected, result);
    }

    @Test
    void testCalcAssignmentAvg_singleScore() {
        Assignment assignment = new Assignment("test1", 10);
        assignment.scores = List.of(95);
        double expected = 95.0;
        double result = assignment.calcAssignmentAvg();
        Assertions.assertEquals(expected, result);
    }
}