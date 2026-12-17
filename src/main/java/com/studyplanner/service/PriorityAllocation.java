package com.studyplanner.service;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;

import com.studyplanner.model.Exam;
import com.studyplanner.model.Subject;

public class PriorityAllocation {
    private double urgencyWeight;
    private double difficultyWeight;
    private double performanceWeight;

    public PriorityAllocation() {
        this.urgencyWeight = 0.4;
        this.difficultyWeight = 0.3;
        this.performanceWeight = 0.3;
    }

    public List<Subject> rankSubjects(List<Subject> subjects, Exam sharedExam, LocalDate currentDate) {
        if (subjects == null)
            throw new IllegalArgumentException("Subjects cannot be null");
        if (subjects.isEmpty())
            throw new IllegalArgumentException("Subjects cannot be empty");
        List<Subject> rankedSubjects = new ArrayList<>(subjects);

        for (Subject subject : rankedSubjects) {
            if (subject == null)
                throw new IllegalArgumentException("Subject field cannot be null");
        }
        if (sharedExam == null)
            throw new IllegalArgumentException("Exam cannot be null");
        if (currentDate == null)
            throw new IllegalArgumentException("Current date cannot be null");

        return sortSubjects(rankedSubjects, sharedExam, currentDate);
    }

    private List<Subject> sortSubjects(List<Subject> rankedSubjects, Exam sharedExam, LocalDate currentDate) {
        List<Double> scores = new ArrayList<>();
        for(Subject subject : rankedSubjects)
            scores.add(calculatePriorityScore(subject, sharedExam, currentDate));
        
        for (int i = 0; i < scores.size(); i++) {
            double maxScore = scores.get(i);
            int maxIdx = i;
            for (int j = i + 1; j < scores.size(); j++) {
                if (maxScore < scores.get(j)) {
                    maxIdx = j;
                    maxScore = scores.get(j);
                }
            }
            if (maxIdx != i) {
                scores.set(maxIdx, scores.get(i));
                scores.set(i, maxScore);

                Subject bestSubject = rankedSubjects.get(maxIdx);
                rankedSubjects.set(maxIdx, rankedSubjects.get(i));
                rankedSubjects.set(i, bestSubject);
            }
        }
        return rankedSubjects;
    }

    public double calculatePriorityScore(Subject subject, Exam sharedExam, LocalDate currentDate) {
        if (subject == null)
            throw new IllegalArgumentException("Subject field cannot be null");

        if (sharedExam == null)
            throw new IllegalArgumentException("Exam cannot be null");

        if (currentDate == null)
            throw new IllegalArgumentException("Current date cannot be null");

        double durationScore;
        if(sharedExam.getExamDate() == null)
            throw new IllegalArgumentException("Exam date cannot be null");

        if (currentDate.isAfter(sharedExam.getExamDate()))
            durationScore = 0;
        else {
            long duration = ChronoUnit.DAYS.between(currentDate, sharedExam.getExamDate());
            durationScore = Math.max(0, 1 - duration / 30.0);
        }

        double performanceScore  = Math.max(0, ((subject.getTargetScore() - subject.getAverageScore()) / subject.getTargetScore()));
        
        double difficultyScore = subject.getDifficulty() / 5.0;
        
        return (urgencyWeight * durationScore) + (difficultyWeight * difficultyScore)
                + (performanceWeight * performanceScore);
    }
}
