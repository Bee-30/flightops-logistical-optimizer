package com.bhavika.flightops;

public class Passenger {
    private final String bookingReference;
    private final String fullName;
    private final String destination;
    private final String priorityLevel;

    public Passenger(String bookingReference, String fullName, String destination, String priorityLevel) {
        this.bookingReference = bookingReference;
        this.fullName = fullName;
        this.destination = destination;
        this.priorityLevel = priorityLevel;
    }

    public String getBookingReference() {
        return bookingReference;
    }

    public String getFullName() {
        return fullName;
    }

    public String getDestination() {
        return destination;
    }

    public String getPriorityLevel() {
        return priorityLevel;
    }

    @Override
    public String toString() {
        return "Booking Ref: " + bookingReference +
                " | Passenger: " + fullName +
                " | Destination: " + destination +
                " | Priority: " + priorityLevel;
    }
}
