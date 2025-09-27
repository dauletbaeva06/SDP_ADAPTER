package com.smarthome;

/**
 * Adapter: Makes SmartTV compatible with SmartDevice interface.
 */
public class SmartTVAdapter implements SmartDevice {
    private final SmartTV tv;

    public SmartTVAdapter(SmartTV tv) {
        this.tv = tv;
    }

    @Override
    public void turnOn() {
        tv.powerUp();
    }

    @Override
    public void turnOff() {
        tv.powerDown();
    }
}
