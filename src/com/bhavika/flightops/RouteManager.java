package com.bhavika.flightops;

import java.util.LinkedList;

public class RouteManager {
    private final LinkedList<FlightRoute> routeLoop;
    private int currentRouteIndex;

    public RouteManager() {
        this.routeLoop = new LinkedList<>();
        this.currentRouteIndex = 0;
    }

    public void addRoute(FlightRoute route) {
        routeLoop.add(route);
    }

    public void viewRoutes() {
        System.out.println("\n--- Continuous Flight Route Loop ---");

        if (routeLoop.isEmpty()) {
            System.out.println("No routes available.");
            return;
        }

        for (int i = 0; i < routeLoop.size(); i++) {
            String marker = i == currentRouteIndex ? "CURRENT -> " : "";
            System.out.println(marker + routeLoop.get(i));
        }
    }

    public void moveToNextRoute() {
        if (routeLoop.isEmpty()) {
            System.out.println("No routes available.");
            return;
        }

        currentRouteIndex = (currentRouteIndex + 1) % routeLoop.size();
        System.out.println("Next route selected: " + routeLoop.get(currentRouteIndex));
    }

    public FlightRoute getCurrentRoute() {
        if (routeLoop.isEmpty()) {
            return null;
        }

        return routeLoop.get(currentRouteIndex);
    }
}
