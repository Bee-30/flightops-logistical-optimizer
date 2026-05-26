package com.bhavika.flightops;

public class Luggage {
    private final String luggageTag;
    private final String passengerName;
    private final double weightKg;

    public Luggage(String luggageTag, String passengerName, double weightKg) {
        this.luggageTag = luggageTag;
        this.passengerName = passengerName;
        this.weightKg = weightKg;
    }

    public String getLuggageTag() {
        return luggageTag;
    }

    public String getPassengerName() {
        return passengerName;
    }

    public double getWeightKg() {
        return weightKg;
    }

    @Override
    public String toString() {
        return "Luggage Tag: " + luggageTag +
                " | Passenger: " + passengerName +
                " | Weight: " + weightKg + "kg";
    }
}
