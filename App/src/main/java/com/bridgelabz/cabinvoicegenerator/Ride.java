package com.bridgelabz.cabinvoicegenerator;

public class Ride {

    public double distance;
    public int time;
    public RideCategory category;

    public Ride(double distance,
                int time,
                RideCategory category) {

        this.distance = distance;
        this.time = time;
        this.category = category;
    }
}