package com.shs.core;
import com.shs.devices.EnergyDevice;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

// JavaFX Property imports
import javafx.beans.property.DoubleProperty;
import javafx.beans.property.SimpleDoubleProperty;

public class Home {
    private final List<EnergyDevice> devices = new ArrayList<>();
    private final EnergyTariff tariff;
    private final DoubleProperty totalCost = new SimpleDoubleProperty(0.0);
    private final DoubleProperty netPowerDrawkW = new SimpleDoubleProperty(0.0);
    private final int timeStepMinutes; 

    public Home(EnergyTariff tariff, int timeStepMinutes) {
        this.tariff = tariff;
        this.timeStepMinutes = timeStepMinutes;
    }

    public void addDevice(EnergyDevice device) {
        devices.add(device);
    }

    // Accessor for the GUI to bind to
    public DoubleProperty totalCostProperty() {
        return totalCost;
    }
    
    // Accessor for the GUI to bind to
    public DoubleProperty netPowerDrawkWProperty() {
        return netPowerDrawkW;
    }

    public void calculateTick(LocalTime time) {
        double currentNetDraw = 0.0;

        // 1. Calculate net power draw (consumption - generation)
        for (EnergyDevice device : devices) {
            currentNetDraw += device.getCurrentPowerDraw();
        }
        netPowerDrawkW.set(currentNetDraw); // Update the property
        
        // 2. Calculate energy consumed (kWh) during this step
        double timeStepHours = timeStepMinutes / 60.0;
        double energyConsumedkWh = currentNetDraw * timeStepHours;
        
        // 3. Calculate cost
        double rate = tariff.getRate(time);
        double cost = energyConsumedkWh * rate;
        
        totalCost.set(totalCost.get() + cost); // Update the property

        // Console Reporting (for debugging/log)
        System.out.printf("[%s] Net Power: %.2f kW | Energy: %.2f kWh | Cost: $%.4f | Total Cost: $%.2f%n",
                time, currentNetDraw, energyConsumedkWh, cost, totalCost.get());
    }

    public List<EnergyDevice> getDevices() {
        return devices;
    }
}