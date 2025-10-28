package com.pluralsight;

import java.util.Random;

public abstract class Vehicle {
    private String name;
    private String color;
    private int fuelCapacity;
    private int numOfPassengers;
    private int speed;
    private int maxSpeed;
    private boolean hasNitro;


    public String getName() {
        return name;
    }

    public String getColor() {
        return color;
    }

    public int getFuelCapacity() {
        return fuelCapacity;
    }

    public int getNumOfPassengers() {
        return numOfPassengers;
    }

    public int getSpeed() {
        return speed;
    }

    public int getMaxSpeed() {
        return maxSpeed;
    }

    public boolean isHasNitro() {
        return hasNitro;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public void setFuelCapacity(int fuelCapacity) {
        this.fuelCapacity = fuelCapacity;
    }

    public void setNumOfPassengers(int numOfPassengers) {
        this.numOfPassengers = numOfPassengers;
    }

    public void setSpeed(int speed) {
        this.speed = speed;
    }

    public void setMaxSpeed(int maxSpeed) {
        this.maxSpeed = maxSpeed;
    }

    public void setHasNitro(boolean hasNitro) {
        this.hasNitro = hasNitro;
    }

    public Vehicle(String name, String color, int fuelCapacity, int numOfPassengers, int speed, boolean hasNitro, int maxSpeed) {
        this.name = name;
        this.color = color;
        this.fuelCapacity = fuelCapacity;
        this.numOfPassengers = numOfPassengers;
        this.speed = speed;
        this.hasNitro = hasNitro;
        this.maxSpeed = maxSpeed;
    }

    public void accelerate(int speed, boolean hasNitro) {

        Random rand = new Random();
       int boost = 0;
        do {
            speed ++;
            if (hasNitro) {
                boost = rand.nextInt(50);
            } else {
                boost = 0;
            }

        } while(speed <= (maxSpeed + boost));
    }


    public void slowDown() {
        do {
            speed --;

        } while (speed <= 0);
    }
}
