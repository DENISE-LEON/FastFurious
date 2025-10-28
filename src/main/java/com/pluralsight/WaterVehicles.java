package com.pluralsight;

public abstract class WaterVehicles extends Vehicle{
    private int waterDepthCapacity;

    public WaterVehicles(String name, String color, String fuelCapacity, int numOfPassengers, int speed, boolean hasNitro, int maxSpeed, int waterDepthCapacity) {
        super(name, color, fuelCapacity, numOfPassengers, speed, hasNitro, maxSpeed);
        this.waterDepthCapacity = waterDepthCapacity;
    }
}
