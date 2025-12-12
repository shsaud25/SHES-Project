package com.shs.events;
import java.time.LocalTime;

public class TimeEvent implements Event {
    private final LocalTime time;

    public TimeEvent(LocalTime time) {
        this.time = time;
    }

    public LocalTime getTime() {
        return time;
    }
}