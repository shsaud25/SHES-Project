package com.shs.automation;
import com.shs.devices.EnergyDevice;
import com.shs.events.Event;
import com.shs.events.Observer;
import com.shs.events.TimeEvent;
import java.time.LocalTime;
import java.util.function.Consumer;
import java.util.function.Predicate;

public class AutomationRule implements Observer {
    private final String description;
    private final Predicate<TimeEvent> condition; 
    private final Consumer<EnergyDevice> action; 
    private final EnergyDevice targetDevice;

    public AutomationRule(String description, EnergyDevice target, LocalTime triggerTime, Consumer<EnergyDevice> action) {
        this.description = description;
        this.targetDevice = target;
        // Simple condition: Check if the event time matches the trigger time
        this.condition = event -> event.getTime().equals(triggerTime);
        this.action = action;
    }

    @Override
    public void update(Event e) {
        if (e instanceof TimeEvent) {
            TimeEvent te = (TimeEvent) e;
            if (condition.test(te)) {
                System.out.println(">>> [RULE TRIGGERED] " + description);
                action.accept(targetDevice);
            }
        }
    }
}