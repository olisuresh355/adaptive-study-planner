package com.studyplanner.model;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
//to store data about exam
public class Exam {
    private Subject subject;
    private LocalDate examDate;
    public Exam(Subject subject,LocalDate examDate){
        if(subject == null)
            throw new IllegalArgumentException("Subject cannot be empty");
        this.subject = subject;
        if(examDate == null)
            throw new IllegalArgumentException("Exam date cannot be empty");
        this.examDate = examDate;
    }
    public Subject getSubject(){
        return subject;
    }
    public LocalDate getExamDate(){
        return examDate;
    }
    public long getDaysRemaining() {
    return ChronoUnit.DAYS.between(examDate.now(), examDate);
}
}
