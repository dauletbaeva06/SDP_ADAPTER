package com.smarthome;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Integration test for SmartHomeApp.
 */
class SmartHomeAppTest {

    @Test
    void testAllDevicesWork() {
        SmartDevice bulb = new SmartBulbAdapter(new SmartBulb());
        SmartDevice tv = new SmartTVAdapter(new SmartTV());
        SmartDevice heater = new SmartHeaterAdapter(new SmartHeater());

        assertAll("All devices should turn on and off without errors",
                () -> assertDoesNotThrow(() -> bulb.turnOn()),
                () -> assertDoesNotThrow(() -> bulb.turnOff()),
                () -> assertDoesNotThrow(() -> tv.turnOn()),
                () -> assertDoesNotThrow(() -> tv.turnOff()),
                () -> assertDoesNotThrow(() -> heater.turnOn()),
                () -> assertDoesNotThrow(() -> heater.turnOff())
        );
    }
}
