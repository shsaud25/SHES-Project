package com.shs.core;
import com.shs.automation.AutomationRule;
import com.shs.devices.Light;
import com.shs.devices.SolarPanel;
import com.shs.events.WeatherEvent;
import java.time.LocalTime;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import javafx.application.Platform;

public class SimulationController {
    public static final int TIME_STEP_MINUTES = 5; 
    public static final long REAL_TIME_DELAY_MS = 100; 

    private Home home;
    private SimulationClock clock;
    private ScheduledExecutorService scheduler;
    
    public SimulationController(Home home) {
        this.home = home;
        this.clock = new SimulationClock(LocalTime.of(8, 0)); // <--- THIS LINE IS CRUCIAL              
        // --- DEVICE & RULE SETUP ---
        Light kitchenLight = new Light("Kitchen Light", 0.05); 
        Light livingRoomLight = new Light("Living Room Light", 0.1); 
        SolarPanel roofSolar = new SolarPanel("Roof Solar Panel", 4.0); 
        
        home.addDevice(kitchenLight);
        home.addDevice(livingRoomLight);
        home.addDevice(roofSolar);
        
        // Initial State
        kitchenLight.turnOn();
        livingRoomLight.turnOn();

        // Rule 1: Turn off Living Room Light at 11:00 PM
        LocalTime rule1Time1 = LocalTime.of(23, 0); 
        AutomationRule rule1 = new AutomationRule(
            "Nighttime Off: Living Room Light", 
            livingRoomLight, 
            rule1Time1, 
            device -> device.turnOff()
        );
        clock.addObserver(rule1);

        //

        // Solar Panel listens to clock (acting as weather source for events)
        clock.addObserver(roofSolar);
    }
    
    // Runnable method for the simulation loop
    private final Runnable simulationTick = () -> {
    // 1. Advance Time and Notify Observers (This is safe)
    // The SimulationClock's property update must be handled by the JFX thread.

    // Move all model updates onto the JavaFX Application Thread
    Platform.runLater(() -> {
        
        // This is the model update logic you had:
        clock.advanceTime(TIME_STEP_MINUTES);
        
        // Manual Weather Profile Events
        if (clock.getCurrentTime().equals(LocalTime.of(12, 0))) {
            clock.notifyObservers(new WeatherEvent("Sunny", 30));
        } else if (clock.getCurrentTime().equals(LocalTime.of(17, 0))) {
            clock.notifyObservers(new WeatherEvent("Cloudy", 25));
        } else if (clock.getCurrentTime().equals(LocalTime.of(20, 0))) {
            clock.notifyObservers(new WeatherEvent("Night", 20));
        }
        
        // Perform energy calculation (which calls set() on home properties)
        home.calculateTick(clock.getCurrentTime());

        // Auto-shutdown condition (can remain here)
        if (clock.getCurrentTime().isAfter(LocalTime.of(23, 55))) {
            // Note: Stopping the scheduler should also be done on the JFX thread, 
            // but we keep the check here for timing and put the shutdown call inside runLater.
            stopSimulation(); 
        }
    });
    // The rest of the Runnable's code goes here (which is nothing in your case)
};

    public void startSimulation() {
        if (scheduler == null || scheduler.isShutdown()) {
            System.out.println("--- Starting Simulation Scheduler ---");
            scheduler = Executors.newSingleThreadScheduledExecutor();
            scheduler.scheduleAtFixedRate(simulationTick, 0, REAL_TIME_DELAY_MS, TimeUnit.MILLISECONDS);
        }
    }
    
    public void stopSimulation() {
        if (scheduler != null && !scheduler.isShutdown()) {
            scheduler.shutdownNow();
            System.out.println("--- Simulation Scheduler Stopped ---");
        }
    }
    
    public SimulationClock getClock() {
        return clock;
    }
}