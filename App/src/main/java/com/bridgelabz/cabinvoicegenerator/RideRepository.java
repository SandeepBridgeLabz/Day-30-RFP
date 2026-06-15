package com.bridgelabz.cabinvoicegenerator;

import java.util.HashMap;

public class RideRepository {

    private final HashMap<String, Ride[]> userRides =
            new HashMap<>();

    public void addRides(String userId,
                         Ride[] rides) {

        userRides.put(userId, rides);
    }

    public Ride[] getRides(String userId) {

        return userRides.get(userId);
    }
}