package com.studyplanner.service;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertThrows;

import java.time.DayOfWeek;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

import org.junit.Test;

import com.studyplanner.model.Availability;
import com.studyplanner.model.ScoredSubject;
import com.studyplanner.model.Subject;

public class TimeAllocatorTest {

    private final TimeAllocator timeAllocator = new TimeAllocator(new ArrayList<>());
    private List<ScoredSubject> ranked = List.of(
            new ScoredSubject(new Subject("Math", 85, 5), 0.9),
            new ScoredSubject(new Subject("Science", 88, 4), 0.6),
            new ScoredSubject(new Subject("English", 90, 3), 0.3));

    @Test
    public void shareStudyBlocks_sixBlocks_returnsThreeTwoOne() {
        assertEquals(List.of(3, 2, 1), timeAllocator.shareStudyBlocks(ranked, 6));
    }

    @Test
    public void shareStudyBlocks_sevenBlocks_returnsFourTwoOne() {
        assertEquals(List.of(4, 2, 1), timeAllocator.shareStudyBlocks(ranked, 7));
    }

    @Test
    public void shareStudyBlocks_zeroBlocks_returnsAllZeros() {
        assertEquals(List.of(0, 0, 0), timeAllocator.shareStudyBlocks(ranked, 0));
    }

    @Test
    public void shareStudyBlocks_nullRanked_throwsException() {
        assertThrows(IllegalArgumentException.class, () -> {
            timeAllocator.shareStudyBlocks(null, 5);
        });
    }

    @Test
    public void shareStudyBlocks_emptyRanked_throwsException() {
        assertThrows(IllegalArgumentException.class, () -> {
            timeAllocator.shareStudyBlocks(new ArrayList<>(), 6);
        });
    }

    @Test
    public void shareStudyBlocks_zeroTotalScore_throwsException() {
        assertThrows(IllegalArgumentException.class, () -> {
            timeAllocator.shareStudyBlocks(List.of(
                    new ScoredSubject(new Subject("Math", 85, 5), 0),
                    new ScoredSubject(new Subject("Science", 88, 4), 0),
                    new ScoredSubject(new Subject("English", 90, 3), 0)),
                    5);
        });
    }

    @Test
    public void calculateStudyBlocks_twoShortSlots_returnsZero() {
        TimeAllocator allocator = new TimeAllocator(List.of(
                new Availability(DayOfWeek.SUNDAY, LocalTime.of(9, 0), LocalTime.of(9, 30)),
                new Availability(DayOfWeek.SUNDAY, LocalTime.of(11, 0), LocalTime.of(11, 30))));

        assertEquals(0L, allocator.calculateStudyBlocks());
    }

}
