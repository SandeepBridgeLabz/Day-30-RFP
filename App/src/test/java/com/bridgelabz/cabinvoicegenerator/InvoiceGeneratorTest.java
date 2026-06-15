package com.bridgelabz.cabinvoicegenerator;


import junit.framework.Assert;
import org.testng.annotations.Test;

public class InvoiceGeneratorTest {

    @Test
    public void givenDistanceAndTime_ShouldReturnFare() {

        Ride ride =
                new Ride(
                        2.0,
                        5,
                        RideCategory.NORMAL);

        InvoiceGenerator generator =
                new InvoiceGenerator();

        double fare =
                generator.calculateFare(ride);


        Assert.assertEquals(
                25.0,
                fare,
                0.0);
    }

    @Test
    public void givenLessDistance_ShouldReturnMinimumFare() {

        Ride ride =
                new Ride(
                        0.1,
                        1,
                        RideCategory.NORMAL);

        InvoiceGenerator generator =
                new InvoiceGenerator();

        double fare =
                generator.calculateFare(ride);

        Assert.assertEquals(
                5.0,
                fare,
                0.0);
    }

    @Test
    public void givenMultipleRides_ShouldReturnTotalFare() {

        Ride[] rides = {
                new Ride(
                        2.0,
                        5,
                        RideCategory.NORMAL),

                new Ride(
                        3.0,
                        10,
                        RideCategory.NORMAL)
        };

        InvoiceGenerator generator =
                new InvoiceGenerator();

        double fare =
                generator.calculateFare(rides);

        Assert.assertEquals(
                65.0,
                fare,
                0.0);
    }

    @Test
    public void givenMultipleRides_ShouldReturnInvoiceSummary() {

        Ride[] rides = {
                new Ride(
                        2.0,
                        5,
                        RideCategory.NORMAL),

                new Ride(
                        3.0,
                        10,
                        RideCategory.NORMAL)
        };

        InvoiceGenerator generator =
                new InvoiceGenerator();

        InvoiceSummary summary =
                generator.calculateFareSummary(
                        rides);

        InvoiceSummary expected =
                new InvoiceSummary(
                        2,
                        65.0);

        Assert.assertEquals(
                expected,
                summary);
    }

    @Test
    public void givenUserId_ShouldReturnInvoiceSummary() {

        Ride[] rides = {
                new Ride(
                        2.0,
                        5,
                        RideCategory.NORMAL),

                new Ride(
                        3.0,
                        10,
                        RideCategory.NORMAL)
        };

        RideRepository repository =
                new RideRepository();

        repository.addRides(
                "USER_1",
                rides);

        InvoiceService service =
                new InvoiceService(repository);

        InvoiceSummary actual =
                service.getInvoiceSummary(
                        "USER_1");

        InvoiceSummary expected =
                new InvoiceSummary(
                        2,
                        65.0);

        Assert.assertEquals(
                expected,
                actual);
    }

    @Test
    public void givenPremiumRide_ShouldReturnFare() {

        Ride ride =
                new Ride(
                        2.0,
                        5,
                        RideCategory.PREMIUM);

        InvoiceGenerator generator =
                new InvoiceGenerator();

        double fare =
                generator.calculateFare(ride);

        Assert.assertEquals(
                40.0,
                fare,
                0.0);
    }
}