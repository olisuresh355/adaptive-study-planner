package com.studyplanner;
import java.time.*;

public class Availability {
    private DayOfWeek day;
    private LocalTime startDate;
    private LocalTime endDate;
    public Availability(DayOfWeek day,LocalTime startDate,LocalTime endDate){
        if(day == null)
            throw new IllegalArgumentException("Day cannot be empty");
        this.day = day;
        if(startDate == null)
            throw new IllegalArgumentException("Start date cannot be empty");
        this.startDate = startDate;
        if(endDate == null)
            throw new IllegalArgumentException("End date cannot be empty");
        if(endDate.isBefore(startDate))
            throw new IllegalArgumentException("End date should come after startDate");
        this.endDate = endDate;
    }
    public DayOfWeek getDay(){
        return this.day;
    }
    public LocalTime getStartDate(){
        return this.startDate;
    }
    public LocalTime getEndDate(){
        return this.endDate;
    }
    public Duration getDuration(){
        return Duration.between(this.startDate,this.endDate);
    }
}
