package com.studyplanner.model;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

import com.studyplanner.model.Subject;

import java.util.List;
import static org.junit.Assert.assertThrows;

public class SubjectTest {
    @Test
    public void testConstructor() {
        Subject subject = new Subject("Science", 90, 4);

        assertEquals("Science", subject.getName());
        assertEquals(90.0, subject.getTargetScore(), 0.001);
        assertEquals(4, subject.getDifficulty());
    }

    @Test
    public void testAddScore() {
        Subject subject = new Subject("Math", 89, 5);

        subject.addScore(85);

        assertEquals(1, subject.getRecentScores().size());
        assertEquals(85.0, subject.getRecentScores().get(0), 0.001);
    }

    @Test
    public void testRecentScores() {
        Subject subject = new Subject("Math", 85, 5);

        subject.addScore(86);
        subject.addScore(89);
        subject.addScore(83);
        subject.addScore(84);
        subject.addScore(88);

        assertEquals(4, subject.getRecentScores().size());
        assertEquals(89.0, subject.getRecentScores().get(0), 0.001);
    }

    @Test
    public void testAverageScore() {
        Subject subject = new Subject("Math", 85, 5);

        assertEquals(0.0, subject.getAverageScore(), 0.001);

        subject.addScore(86);
        subject.addScore(89);
        subject.addScore(83);
        subject.addScore(84);

        assertEquals(85.5, subject.getAverageScore(), 0.001);
    }

    @Test
    public void testDefensiveCopy() {
        Subject subject = new Subject("Math", 85, 5);

        subject.addScore(80);

        List<Double> scores = subject.getRecentScores();
        scores.set(0, 50.0);

        assertEquals(80.0, subject.getRecentScores().get(0), 0.001);

    }

    @Test
    public void testInvalidScore() {
        Subject subject = new Subject("Math", 85, 5);

        assertThrows(IllegalArgumentException.class, () -> {
            subject.addScore(105);
        });

        assertThrows(IllegalArgumentException.class, () -> {
            subject.addScore(-2);
        });
    }

    @Test
    public void testSpaceNameConstructor() {
        assertThrows(IllegalArgumentException.class, () -> {
            Subject subject1 = new Subject("    ", 85, 5);
        });
    }

    @Test
    public void testNullNameConstructor() {
        assertThrows(IllegalArgumentException.class, () -> {
            Subject subject = new Subject(null, 85, 5);
        });
    }

    @Test
    public void testInvalidTargetScoresConstructor() {
        assertThrows(IllegalArgumentException.class, () -> {
            Subject subject1 = new Subject("Math", -5, 5);
        });
        assertThrows(IllegalArgumentException.class, () -> {
            Subject subject2 = new Subject("Math", 105, 5);
        });
    }

    @Test
    public void testInvalidDifficultyConstructor() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Subject("Math", 85, 6);
        });

        assertThrows(IllegalArgumentException.class, () -> {
            new Subject("Math", 85, 0);
        });
    }
}
