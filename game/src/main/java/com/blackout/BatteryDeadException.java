package com.blackout;

// VIVA POINT: Demonstrates creating custom checked exceptions
public class BatteryDeadException extends Exception {
    public BatteryDeadException(String message) {
        super(message);
    }
}