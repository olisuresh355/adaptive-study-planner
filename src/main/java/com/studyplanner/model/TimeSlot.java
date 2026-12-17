package com.studyplanner.model;
import java.time.Duration;
import java.time.LocalDateTime;
//to store data about timeslots
public class TimeSlot {
    private LocalDateTime startDateTime;
    private LocalDateTime endDateTime;
    public TimeSlot(LocalDateTime startDateTime,LocalDateTime endDateTime){
        if(startDateTime == null)
            throw new IllegalArgumentException("Start Date and Time cannot be empty");
        this.startDateTime = startDateTime;
        if(endDateTime == null)
            throw new IllegalArgumentException("End Date and Time cannot be empty");
        if(!endDateTime.isAfter(startDateTime))
            throw new IllegalArgumentException("Start Date and Time must be before End Date and Time");
        this.endDateTime = endDateTime;
    }
    public LocalDateTime getStartDateTime(){
        return this.startDateTime;
    }
    public LocalDateTime getEndDateTime(){
        return this.endDateTime;
    }
    public Duration getDuration(){
        return Duration.between(this.startDateTime, this.endDateTime);
    }
}
