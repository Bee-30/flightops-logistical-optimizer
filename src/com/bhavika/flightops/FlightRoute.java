package com.bhavika.flightops;

public class FlightRoute {
    private final String routeCode;
    private final String origin;
    private final String destination;

    public FlightRoute(String routeCode, String origin, String destination) {
        this.routeCode = routeCode;
        this.origin = origin;
        this.destination = destination;
    }

    @Override
    public String toString() {
        return routeCode + " | " + origin + " -> " + destination;
    }
}
