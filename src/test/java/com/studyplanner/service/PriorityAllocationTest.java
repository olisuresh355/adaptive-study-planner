package com.studyplanner.service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertThrows;
import com.studyplanner.model.Exam;
import com.studyplanner.model.Subject;

public class PriorityAllocationTest {
    private PriorityAllocation priorityAllocation;
    private LocalDate currentDate;
    private Exam sharedExam;
    private Subject baseSubject;
    List<Subject> subjects = new ArrayList<>();

    @Before
    public void setUp() {
        priorityAllocation = new PriorityAllocation();
        currentDate = LocalDate.of(2026, 5, 1);
        baseSubject = new Subject("Mathematics", 85.0, 5);
        sharedExam = new Exam(baseSubject, LocalDate.of(2026, 5, 16)); // 15 days away
        subjects.addAll(
                List.of(
                        new Subject("Math", 85, 5),
                        new Subject("Science", 88, 4),
                        new Subject("English", 90, 3)));
    }

    @Test
    public void calculatePriorityScore_validInputs_returnsExpectedScore() {
        assertEquals(0.5 * 0.4 + 1 * 0.3 + 1 * 0.3,
                priorityAllocation.calculatePriorityScore(
                        baseSubject,
                        sharedExam,
                        currentDate),
                0.001);
    }

    @Test
    public void calculatePriorityScore_nullSubject_returnsException() {
        assertThrows(IllegalArgumentException.class, () -> {
            priorityAllocation.calculatePriorityScore(
                    null,
                    sharedExam,
                    currentDate);
        });
    }

    @Test
    public void calculatePriorityScore_nullSharedExam_returnsException() {
        assertThrows(IllegalArgumentException.class, () -> {
            priorityAllocation.calculatePriorityScore(
                    baseSubject,
                    null,
                    currentDate);
        });
    }

    @Test
    public void calculatePriorityScore_nullCurrentDate_returnsException() {
        assertThrows(IllegalArgumentException.class, () -> {
            priorityAllocation.calculatePriorityScore(
                    baseSubject,
                    sharedExam,
                    null);
        });
    }

    @Test
    public void calculatePriorityScore_afterExamDate_returnsExpectedScore() {
        assertEquals(0 * 0.4 + 1 * 0.3 + 1 * 0.3,
                priorityAllocation.calculatePriorityScore(
                        baseSubject,
                        sharedExam,
                        LocalDate.of(2026, 5, 17)),
                0.001);
    }

    @Test
    public void calculatePriorityScore_lowerBoundCurrentDate_returnsExpectedScore() {
        assertEquals(0 * 0.4 + 1 * 0.3 + 1 * 0.3,
                priorityAllocation.calculatePriorityScore(
                        baseSubject,
                        sharedExam,
                        LocalDate.of(2026, 4, 16)),
                0.001);
    }

    @Test
    public void calculatePriorityScore_beyondLowerBoundCurrentDate_returnsExpectedScore() {
        assertEquals(0 * 0.4 + 1 * 0.3 + 1 * 0.3,
                priorityAllocation.calculatePriorityScore(
                        baseSubject,
                        sharedExam,
                        LocalDate.of(2026, 3, 16)),
                0.001);
    }

    @Test
    public void rankSubjects_validInputs_returnsSortedSubjectList() {
        for (int i = 0; i < 3; i++) {
            assertEquals(
                    subjects.get(i).getName(),
                    priorityAllocation.rankSubjects(subjects, sharedExam, currentDate).get(i).getName());
        }
    }

    @Test
    public void rankSubjects_nullSubjects_returnsException() {
        assertThrows(IllegalArgumentException.class, () -> {
            priorityAllocation.rankSubjects(
                    null,
                    sharedExam,
                    currentDate);
        });
    }

    @Test
    public void rankSubjects_emptySubjects_returnsException() {
        assertThrows(IllegalArgumentException.class, () -> {
            priorityAllocation.rankSubjects(
                    new ArrayList<>(),
                    sharedExam,
                    currentDate);
        });
    }

    @Test
    public void rankSubjects_nullSharedExam_returnsException() {
        assertThrows(IllegalArgumentException.class, () -> {
            priorityAllocation.rankSubjects(
                    subjects,
                    null,
                    currentDate);
        });
    }

    @Test
    public void rankSubjects_nullCurrentDate_returnsException() {
        assertThrows(IllegalArgumentException.class, () -> {
            priorityAllocation.rankSubjects(
                    subjects,
                    sharedExam,
                    null);
        });
    }

}
