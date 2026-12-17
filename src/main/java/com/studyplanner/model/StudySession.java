package com.studyplanner.model;
//to give a study session according to timeslot
public class StudySession {
    private Subject subject;
    private TimeSlot timeSlot;
    public StudySession(Subject subject, TimeSlot timeSlot){
        if(subject == null)
            throw new IllegalArgumentException("Subject cannot be empty");
        this.subject = subject;
        if(timeSlot == null)
            throw new IllegalArgumentException("Time Slot cannot be empty");
        this.timeSlot = timeSlot;
    }
    public Subject getSubject(){
        return this.subject;
    }
    public TimeSlot getTimeSlot(){
        return this.timeSlot;
    }
}
