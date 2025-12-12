package com.shs.core;
import com.shs.events.Observable;
import com.shs.events.Observer;
import com.shs.events.TimeEvent;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

// JavaFX Property added for GUI
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

public class SimulationClock implements Observable {
    
    // Changed to StringProperty to easily bind time display in the GUI
    private final StringProperty currentTime = new SimpleStringProperty(); 
    private final List<Observer> observers = new ArrayList<>();
    
    public SimulationClock(LocalTime startTime) {
        this.currentTime.set(startTime.toString());
    }

    public LocalTime getCurrentTime() {
        return LocalTime.parse(currentTime.get());
    }
    
    public StringProperty currentTimeProperty() {
        return currentTime;
    }

    public void advanceTime(int minutes) {
        LocalTime newTime = getCurrentTime().plusMinutes(minutes);
        this.currentTime.set(newTime.toString()); // Update the property
        notifyObservers(new TimeEvent(newTime));
    }

    @Override
    public void addObserver(Observer o) {
        observers.add(o);
    }

    @Override
    public void removeObserver(Observer o) {
        observers.remove(o);
    }

    @Override
    public void notifyObservers(com.shs.events.Event e) {
        for (Observer o : observers) {
            o.update(e);
        }
    }
}