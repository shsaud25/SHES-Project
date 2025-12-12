package com.shs.devices;
import com.shs.events.Observer;
import com.shs.events.Event;

// JavaFX Properties added for GUI (though not fully utilized here, they show intent)
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

public abstract class EnergyDevice implements Observer {
    protected final String id;
    protected boolean isOn;
    protected final double basePowerConsumptionkW; 
    
    // Property for displaying state in GUI
    protected final StringProperty status = new SimpleStringProperty("OFF"); 

    public EnergyDevice(String id, double basePowerConsumptionkW) {
        this.id = id;
        this.basePowerConsumptionkW = basePowerConsumptionkW;
    }

    public void turnOn() {
        this.isOn = true;
        this.status.set("ON");
        System.out.println("[" + id + "] turned ON.");
    }

    public void turnOff() {
        this.isOn = false;
        this.status.set("OFF");
        System.out.println("[" + id + "] turned OFF.");
    }

    public boolean isOn() {
        return isOn;
    }

    public String getId() {
        return id;
    }

    public StringProperty statusProperty() {
        return status;
    }

    public abstract double getCurrentPowerDraw();
    
    @Override
    public void update(Event e) {
        // Default implementation
    }
}