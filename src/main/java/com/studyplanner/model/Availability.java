package com.studyplanner.model;
import java.time.*;

public class Availability {
    private DayOfWeek day;
    private LocalTime startTime;
    private LocalTime endTime;
    public Availability(DayOfWeek day,LocalTime startTime,LocalTime endTime){
        if(day == null)
            throw new IllegalArgumentException("Day cannot be empty");
        this.day = day;
        if(startTime == null)
            throw new IllegalArgumentException("Start date cannot be empty");
        this.startTime = startTime;
        if(endTime == null)
            throw new IllegalArgumentException("End date cannot be empty");
        if(endTime.isBefore(startTime))
            throw new IllegalArgumentException("End date should come after startTime");
        this.endTime = endTime;
    }
    public DayOfWeek getDay(){
        return this.day;
    }
    public LocalTime getStartTime(){
        return this.startTime;
    }
    public LocalTime getEndTime(){
        return this.endTime;
    }
    public Duration getDuration(){
        return Duration.between(this.startTime,this.endTime);
    }
}
