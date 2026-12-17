package com.studyplanner.service;

import java.util.ArrayList;
import java.util.List;

import com.studyplanner.model.Availability;
import com.studyplanner.model.ScoredSubject;

public class TimeAllocator {
    private List<Availability> availabilities;

    public TimeAllocator(List<Availability> availabilities) {
        if(availabilities == null)
            throw new IllegalArgumentException("List of availabilities cannot be null");
        this.availabilities = availabilities;
    }

    public long calculateStudyBlocks() {
        long blocks = 0;
        for(Availability availability : availabilities){
            blocks += (availability.getDuration().toMinutes() + 10) / 55;
        }
        return blocks;
    }

    public List<Integer> shareStudyBlocks(List<ScoredSubject> ranked, long totalStudyBlocks) {
        if(ranked == null)
            throw new IllegalArgumentException("Scored subjects cannot be null");

        if(ranked.isEmpty())
            throw new IllegalArgumentException("Scored subjects cannot be empty");

        double totalScore = 0;
        for (ScoredSubject scoreSubject : ranked) {
            totalScore += scoreSubject.getScore();
        }
        if(totalScore == 0)
            throw new IllegalArgumentException("Total score must be greater than 0");

        List<Integer> sharedSubjects = new ArrayList<>();

        long remainingShares = totalStudyBlocks;

        for (ScoredSubject scoreSubject : ranked) {
            int share = (int) ((scoreSubject.getScore() * totalStudyBlocks) / totalScore + 1e-9);
            sharedSubjects.add(share);
            remainingShares -= share;
        }

        for(int i = 0; i < remainingShares; i++){
            sharedSubjects.set(i, sharedSubjects.get(i) + 1);
        }
        return sharedSubjects;
    }
}
