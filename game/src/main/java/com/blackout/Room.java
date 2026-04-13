package com.blackout;

// VIVA POINT: Abstraction - We can't instantiate a generic Room, only specific child rooms.
public abstract class Room {
    protected String roomName;
    protected String description;

    public Room(String roomName, String description) {
        this.roomName = roomName;
        this.description = description;
    }

    public String getRoomName() {
        return roomName;
    }

    public String getDescription() {
        return description;
    }

    // VIVA POINT: Polymorphism setup. 
    // Every child class MUST implement its own version of this method.
    public abstract void enterRoom(Player player) throws BatteryDeadException;
}