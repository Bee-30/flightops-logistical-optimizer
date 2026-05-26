package com.bhavika.flightops;

public class SampleData {
    public static void load(PassengerManager passengerManager, LuggageManager luggageManager, RouteManager routeManager) {
        passengerManager.addPassenger(new Passenger("FR102A", "Aisha Khan", "London", "Priority"));
        passengerManager.addPassenger(new Passenger("FR204B", "Daniel Murphy", "Paris", "Standard"));
        passengerManager.addPassenger(new Passenger("FR309C", "Mira Sharma", "Berlin", "Priority"));
        passengerManager.addPassenger(new Passenger("FR411D", "Laura Smith", "Madrid", "Standard"));
        passengerManager.addPassenger(new Passenger("FR512E", "Adam Novak", "Rome", "Standard"));

        luggageManager.loadLuggage(new Luggage("LUG1001", "Aisha Khan", 18.5));
        luggageManager.loadLuggage(new Luggage("LUG1002", "Daniel Murphy", 22.0));
        luggageManager.loadLuggage(new Luggage("LUG1003", "Mira Sharma", 19.7));
        luggageManager.loadLuggage(new Luggage("LUG1004", "Laura Smith", 20.2));

        routeManager.addRoute(new FlightRoute("FR-DUB-LON", "Dublin", "London"));
        routeManager.addRoute(new FlightRoute("FR-LON-PAR", "London", "Paris"));
        routeManager.addRoute(new FlightRoute("FR-PAR-BER", "Paris", "Berlin"));
        routeManager.addRoute(new FlightRoute("FR-BER-DUB", "Berlin", "Dublin"));
    }
}
