package com.studyplanner.model;

public class ScoredSubject {
    private final Subject subject;
    private final double score;

    public ScoredSubject(Subject subject, double score) {
        this.subject = subject;
        this.score = score;
    }

    public Subject getSubject() {
        return subject;
    }

    public double getScore() {
        return score;
    }
}