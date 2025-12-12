package com.shs.core;
import java.time.LocalTime;

public class EnergyTariff {
    private final double defaultRate; // $/kWh

    public EnergyTariff(double defaultRate) {
        this.defaultRate = defaultRate;
    }

    // Returns the cost per kWh based on the current time
    public double getRate(LocalTime time) {
        return defaultRate; 
    }
}