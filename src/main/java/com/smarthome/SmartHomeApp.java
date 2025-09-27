package com.smarthome;

/**
 * Client: Demonstrates controlling smart devices through adapters.
 */
public class SmartHomeApp {
    public static void main(String[] args) {
        // Create devices wrapped in their adapters
        SmartDevice bulb = new SmartBulbAdapter(new SmartBulb());
        SmartDevice tv = new SmartTVAdapter(new SmartTV());
        SmartDevice heater = new SmartHeaterAdapter(new SmartHeater());

        System.out.println("=== Turning devices ON ===");
        bulb.turnOn();
        tv.turnOn();
        heater.turnOn();

        System.out.println("\n=== After some time... Turning devices OFF ===");
        bulb.turnOff();
        tv.turnOff();
        heater.turnOff();
    }
}
