package com.studyplanner.model;

import java.time.DayOfWeek;
import java.time.Duration;
import java.time.LocalTime;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertThrows;

import org.junit.Test;

public class AvailabilityTest {
    @Test
    public void testConstructor() {
        Availability available = new Availability(
                DayOfWeek.FRIDAY,
                LocalTime.of(9, 30),
                LocalTime.of(12, 30));
        assertEquals(DayOfWeek.FRIDAY, available.getDay());
        assertEquals(LocalTime.of(9, 30), available.getStartTime());
        assertEquals(LocalTime.of(12, 30), available.getEndTime());
    }

    @Test
    public void testNullDayConstructor() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Availability(null, LocalTime.of(9, 30), LocalTime.of(12, 30));
        });
    }

    @Test
    public void testNullStartDayConstructor() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Availability(DayOfWeek.SUNDAY, null, LocalTime.of(12, 30));
        });
    }

    @Test
    public void testNullEndDayConstructor() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Availability(DayOfWeek.SUNDAY, LocalTime.of(9, 30), null);
        });
    }

    @Test
    public void testStartDayAfterEndDay() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Availability(DayOfWeek.SUNDAY, LocalTime.of(12, 30), LocalTime.of(9, 30));
        });
    }

    @Test
    public void testGetDuration() {
        Availability available = new Availability(DayOfWeek.MONDAY,
                LocalTime.of(9, 30),
                LocalTime.of(12, 30));
        assertEquals(Duration.ofMinutes(180), available.getDuration());
    }
}
