package com.pluralsight;

public abstract class AirVehicle extends Vehicle{
    private int heightCapacity;

    public AirVehicle(String name, String color, int fuelCapacity, int numOfPassengers, int speed, boolean hasNitro, int maxSpeed, int heightCapacity) {
        super(name, color, fuelCapacity, numOfPassengers, speed, hasNitro, maxSpeed);
        this.heightCapacity = heightCapacity;
    }
}
