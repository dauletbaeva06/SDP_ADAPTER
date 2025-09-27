package com.smarthome;

/**
 * Adapter: Makes SmartHeater compatible with SmartDevice interface.
 */
public class SmartHeaterAdapter implements SmartDevice {
    private final SmartHeater heater;

    public SmartHeaterAdapter(SmartHeater heater) {
        this.heater = heater;
    }

    @Override
    public void turnOn() {
        heater.startHeating();
    }

    @Override
    public void turnOff() {
        heater.stopHeating();
    }
}
