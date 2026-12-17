package com.studyplanner.model;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertThrows;

import java.time.Duration;
import java.time.LocalDateTime;

import org.junit.Test;

import com.studyplanner.model.TimeSlot;

public class TimeSlotTest {
    @Test
    public void testTimeSlotConstructor() {
        LocalDateTime start = LocalDateTime.of(
                2026,
                12, 11,
                12, 30);
        LocalDateTime end = LocalDateTime.of(
                2026,
                12, 11,
                15, 30);
        TimeSlot timeSlot = new TimeSlot(start, end);
        assertEquals(start, timeSlot.getStartDateTime());
        assertEquals(end, timeSlot.getEndDateTime());
    }

    @Test
    public void testNullStartDateConstructor() {
        LocalDateTime end = LocalDateTime.of(2026,
                12, 11,
                12, 30);
        assertThrows(IllegalArgumentException.class, () -> {
            new TimeSlot(null, end);
        });
    }

    @Test
    public void testNullEndDateConstructor() {
        LocalDateTime start = LocalDateTime.of(2026,
                12, 11,
                12, 30);
        assertThrows(IllegalArgumentException.class, () -> {
            new TimeSlot(start, null);
        });
    }

    @Test
    public void testStartTimeAfterEndTime() {
        LocalDateTime start = LocalDateTime.of(
                2026,
                12, 11,
                15, 30);
        LocalDateTime end = LocalDateTime.of(
                2026,
                12, 11,
                12, 30);

        assertThrows(IllegalArgumentException.class, () -> {
            new TimeSlot(start, end);
        });
    }

    @Test
    public void testEndBeforeStart() {
        LocalDateTime time = LocalDateTime.of(
                2026,
                12, 11,
                12, 30);

        assertThrows(IllegalArgumentException.class, () -> {
            new TimeSlot(time, time);
        });
    }

    @Test
    public void testGetDuration() {
        LocalDateTime start = LocalDateTime.of(
                2026,
                12, 11,
                12, 30);
        LocalDateTime end = LocalDateTime.of(
                2026,
                12, 11,
                15, 30);
        TimeSlot timeSlot = new TimeSlot(start, end);
        assertEquals(Duration.ofMinutes(180),
                timeSlot.getDuration());
    }
}
