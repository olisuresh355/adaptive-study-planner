package com.studyplanner.model;

import java.time.LocalDateTime;

import org.junit.Test;

import com.studyplanner.model.StudySession;
import com.studyplanner.model.Subject;
import com.studyplanner.model.TimeSlot;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertThrows;

public class StudySessionTest {
    @Test
    public void testStudySessionConstructor() {
        Subject subject = new Subject(
                "Math",
                85,
                5);
        LocalDateTime start = LocalDateTime.of(
                2026,
                12, 30,
                23, 30);
        LocalDateTime end = LocalDateTime.of(
                2027,
                1, 1,
                2, 30);
        TimeSlot timeSlot = new TimeSlot(start, end);
        StudySession studySession = new StudySession(
                subject,
                timeSlot);
        assertEquals(subject,studySession.getSubject());
        assertEquals(timeSlot,studySession.getTimeSlot());
    }
    @Test
    public void testNullSubject(){
        LocalDateTime start = LocalDateTime.of(
                2026,
                12, 30,
                23, 30);
        LocalDateTime end = LocalDateTime.of(
                2027,
                1, 1,
                2, 30);
        TimeSlot timeSlot = new TimeSlot(start, end);
        assertThrows(IllegalArgumentException.class,()->{
            new StudySession(null,timeSlot);
        } );
    }
    @Test
    public void testNullTimeSlot() {
        Subject subject = new Subject(
                "Math",
                85,
                5);
                assertThrows(IllegalArgumentException.class,()->{
                    new StudySession(subject,null);
                });
    }
}
