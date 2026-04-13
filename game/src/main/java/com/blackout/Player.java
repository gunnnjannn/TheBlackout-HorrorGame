package com.blackout;

public class Player {
    // VIVA POINT: Encapsulation - Variables are private
    private int batteryLevel;
    private boolean hasKey;

    public Player() {
        this.batteryLevel = 100; // Start with full battery
        this.hasKey = false;
    }

    // VIVA POINT: Controlled state modification
    public void drainBattery(int amount) throws BatteryDeadException {
        this.batteryLevel -= amount;
        
        // If battery drops to 0 or below, throw our custom exception!
        if (this.batteryLevel <= 0) {
            this.batteryLevel = 0;
            throw new BatteryDeadException("The flashlight died. The darkness consumes you.");
        }
    }

    // Getters and Setters
    public int getBatteryLevel() {
        return batteryLevel;
    }

    public boolean hasKey() {
        return hasKey;
    }

    public void pickUpKey() {
        this.hasKey = true;
    }
}