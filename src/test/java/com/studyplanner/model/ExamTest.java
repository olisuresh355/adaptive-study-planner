
package com.studyplanner.model;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertThrows;

import java.time.LocalDate;

import org.junit.Test;

import com.studyplanner.model.Exam;
import com.studyplanner.model.Subject;

public class ExamTest {

    @Test
    public void testConstructor() {
        Subject subject = new Subject("Math", 85, 5);
        LocalDate localDate = LocalDate.of(2026, 12, 20);

        Exam exam = new Exam(subject, localDate);

        assertSame(subject, exam.getSubject());
        assertSame(localDate, exam.getExamDate());
    }

    @Test
    public void testNullSubject() {
        LocalDate localDate = LocalDate.of(2026, 12, 20);

        assertThrows(IllegalArgumentException.class, () -> {
            new Exam(null, localDate);
        });
    }

    @Test
    public void testNullExamDate() {
        Subject subject = new Subject("Math", 85, 5);

        assertThrows(IllegalArgumentException.class, () -> {
            new Exam(subject, null);
        });
    }

    @Test
    public void testGetSubject() {
        Subject subject = new Subject("Math", 85, 5);
        LocalDate localDate = LocalDate.of(2026, 12, 20);

        Exam exam = new Exam(subject, localDate);

        assertSame(subject, exam.getSubject());
    }

    @Test
    public void testGetExamDate() {
        Subject subject = new Subject("Math", 85, 5);
        LocalDate localDate = LocalDate.of(2026, 12, 20);

        Exam exam = new Exam(subject, localDate);

        assertSame(localDate, exam.getExamDate());
    }

    @Test
    public void testGetDaysRemaining() {
        Subject subject = new Subject("Math", 85, 5);
        LocalDate examDate = LocalDate.now().plusDays(13);
        Exam exam = new Exam(subject, examDate);
        long expectedDays = 13;
        assertEquals(expectedDays, exam.getDaysRemaining());
    }
}
