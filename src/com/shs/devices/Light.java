package com.shs.devices;

public class Light extends EnergyDevice {

    public Light(String id, double basePowerConsumptionkW) {
        super(id, basePowerConsumptionkW);
    }

    @Override
    public double getCurrentPowerDraw() {
        return isOn ? basePowerConsumptionkW : 0.0;
    }
}