package com.studyplanner.model;

import java.util.List;
import java.util.ArrayList;
//to store the information about subject
public class Subject {
    private String name;
    private double targetScore;
    private int difficulty;
    private List<Double> recentScores;

    public Subject(String name, double targetScore, int difficulty) {
        if(name == null || name.isBlank()){
            throw new IllegalArgumentException("Name cannot be empty");
        }else{
            this.name = name;
        }
        if(targetScore <= 0 || targetScore > 100)
            throw new IllegalArgumentException("Target score must be between 1 and 100");
        this.targetScore = targetScore;
        if(difficulty < 1 || difficulty > 5)
            throw new IllegalArgumentException("Difficulty must be between 1 and 5");
        this.difficulty = difficulty;
        this.recentScores = new ArrayList<>();
    }

    public String getName() {
        return this.name;
    }

    public double getTargetScore() {
        return this.targetScore;
    }

    public int getDifficulty() {
        return this.difficulty;
    }

    public List<Double> getRecentScores() {
        return new ArrayList<>(this.recentScores);
    }

    public void addScore(double score) {
        if (score > 100 || score < 0) {
            throw new IllegalArgumentException("Score must be between 0 and 100");
        } else {
            if(recentScores.size() == 4)
                recentScores.remove(0);
            this.recentScores.add(score);
        }
    }

    public double getAverageScore(){
        if(recentScores.isEmpty())
            return 0;
        double sum = 0;
        for(double score : recentScores){
            sum += score;
        }
        return sum / recentScores.size();
    }
}
