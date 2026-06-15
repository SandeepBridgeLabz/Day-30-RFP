package com.bridgelabz.cabinvoicegenerator;

public class InvoiceGenerator {

    public double calculateFare(Ride ride) {

        double fare =
                ride.distance * ride.category.costPerKm +
                        ride.time * ride.category.costPerMinute;

        return Math.max(
                fare,
                ride.category.minimumFare);
    }

    public double calculateFare(Ride[] rides) {

        double totalFare = 0;

        for (Ride ride : rides) {
            totalFare += calculateFare(ride);
        }

        return totalFare;
    }

    public InvoiceSummary calculateFareSummary(
            Ride[] rides) {

        double totalFare = calculateFare(rides);

        return new InvoiceSummary(
                rides.length,
                totalFare);
    }
}