package com.shs.devices;
import com.shs.events.Event;
import com.shs.events.WeatherEvent;

public class SolarPanel extends EnergyDevice {
    private double efficiencyFactor = 1.0; 

    public SolarPanel(String id, double maxPowerGenerationkW) {
        // Use negative for generation
        super(id, -maxPowerGenerationkW); 
        this.isOn = true; // Always "on" but production varies
        this.status.set("Generating");
    }

    @Override
    public double getCurrentPowerDraw() {
        // Power draw is negative (generation). Scales with efficiency factor.
        return basePowerConsumptionkW * efficiencyFactor; 
    }
    
    // React to weather changes
    @Override
    public void update(Event e) {
        if (e instanceof WeatherEvent) {
            WeatherEvent we = (WeatherEvent) e;
            String condition = we.getCondition();
            
            if ("Sunny".equals(condition)) {
                efficiencyFactor = 1.0; 
            } else if ("Cloudy".equals(condition)) {
                efficiencyFactor = 0.3; 
            } else if ("Night".equals(condition)) {
                efficiencyFactor = 0.0; 
            }
            this.status.set(String.format("Generating (%.0f%%)", efficiencyFactor * 100));
        }
    }
}