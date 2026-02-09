package com.example.carwash.model;

public enum SubscriptionType {

    WEEKLY(500),
    MONTHLY(1800),
    YEARLY(20000);

    private final double fee;

    SubscriptionType(double fee) {
        this.fee = fee;
    }

    public double getFee() {
        return fee;
    }
}
