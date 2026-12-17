import org.example.Assignment;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Arrays;

class AssignmentTest {

    @Test
    void constructor_setsFieldsAndEmptyScores() {
        Assignment assignment = new Assignment("Exam01", 30);
        Assertions.assertTrue(assignment.getAssignmentId().matches("A\\d{2,}"));
        Assertions.assertEquals("Exam01", assignment.getAssignmentName());
        Assertions.assertEquals(30, assignment.getWeight());
        Assertions.assertTrue(assignment.getScores().isEmpty());
    }

    @Test
    void calcAssignmentAvg_normalScores_returnsAverage() {
        Assignment assignment = new Assignment("A1", 100);
        assignment.setScores(new ArrayList<>(Arrays.asList(80, 90, 100)));
        Assertions.assertEquals(90, assignment.calcAssignmentAvg(), 0.0001);
    }

    @Test
    void calcAssignmentAvg_withNull_ignoresNull() {
        Assignment assignment = new Assignment("A1", 100);
        assignment.setScores(new ArrayList<>(Arrays.asList(80, null, 100)));
        Assertions.assertEquals(90, assignment.calcAssignmentAvg(), 0.0001);
    }

    @Test
    void calcAssignmentAvg_noScores_returnsZero() {
        Assertions.assertEquals(0, new Assignment("A1", 100).calcAssignmentAvg(), 0.0001);
    }

    @Test
    void toString_containsIdNameAndWeight() {
        Assignment assignment = new Assignment("Exam01", 30);
        String result = assignment.toString();
        Assertions.assertTrue(result.contains(assignment.getAssignmentId()));
        Assertions.assertTrue(result.contains("Exam01"));
        Assertions.assertTrue(result.contains("30.0"));
    }
}