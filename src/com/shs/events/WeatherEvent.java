package com.shs.events;

public class WeatherEvent implements Event {
    private final String condition;
    private final int temperature;

    public WeatherEvent(String condition, int temperature) {
        this.condition = condition;
        this.temperature = temperature;
    }

    public String getCondition() {
        return condition;
    }

    public int getTemperature() {
        return temperature;
    }
}