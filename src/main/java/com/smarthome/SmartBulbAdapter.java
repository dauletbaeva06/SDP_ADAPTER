package com.smarthome;

/**
 * Adapter: Makes SmartBulb compatible with SmartDevice interface.
 */
public class SmartBulbAdapter implements SmartDevice {
    private final SmartBulb bulb;

    public SmartBulbAdapter(SmartBulb bulb) {
        this.bulb = bulb;
    }

    @Override
    public void turnOn() {
        bulb.bulbPowerOn();
    }

    @Override
    public void turnOff() {
        bulb.bulbPowerOff();
    }
}
