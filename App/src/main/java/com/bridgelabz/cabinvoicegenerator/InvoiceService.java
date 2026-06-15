package com.bridgelabz.cabinvoicegenerator;

public class InvoiceService {

    private final RideRepository repository;

    public InvoiceService(RideRepository repository) {
        this.repository = repository;
    }

    public InvoiceSummary getInvoiceSummary(
            String userId) {

        Ride[] rides =
                repository.getRides(userId);

        InvoiceGenerator generator =
                new InvoiceGenerator();

        return generator.calculateFareSummary(
                rides);
    }
}