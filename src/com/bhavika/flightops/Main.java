package com.bhavika.flightops;

import java.util.Scanner;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);

    private static final PassengerManager passengerManager = new PassengerManager();
    private static final LuggageManager luggageManager = new LuggageManager();
    private static final RouteManager routeManager = new RouteManager();

    public static void main(String[] args) {
        SampleData.load(passengerManager, luggageManager, routeManager);

        System.out.println("=================================================");
        System.out.println("          FLIGHTOPS LOGISTICAL OPTIMIZER");
        System.out.println("=================================================");
        System.out.println("Java | Queue | Stack | HashMap | LinkedList");
        System.out.println("Airline operations simulator for passenger boarding, luggage handling and route workflows.");

        boolean running = true;

        while (running) {
            printMenu();
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1" -> addPassenger();
                case "2" -> passengerManager.viewBoardingQueues();
                case "3" -> passengerManager.boardNextPassenger();
                case "4" -> lookupPassenger();
                case "5" -> loadLuggage();
                case "6" -> luggageManager.unloadLastLuggage();
                case "7" -> luggageManager.viewCargoHold();
                case "8" -> routeManager.viewRoutes();
                case "9" -> routeManager.moveToNextRoute();
                case "10" -> printOperationsSummary();
                case "11" -> {
                    System.out.println("FlightOps Logistical Optimizer closed.");
                    running = false;
                }
                default -> System.out.println("Invalid option. Please choose between 1 and 11.");
            }
        }
    }

    private static void printMenu() {
        System.out.println("\n---------------- MENU ----------------");
        System.out.println("1. Add passenger to boarding queue");
        System.out.println("2. View boarding queues");
        System.out.println("3. Board next passenger");
        System.out.println("4. Find passenger by booking reference");
        System.out.println("5. Load luggage into aircraft cargo hold");
        System.out.println("6. Unload last luggage from cargo hold");
        System.out.println("7. View aircraft cargo hold");
        System.out.println("8. View continuous flight route loop");
        System.out.println("9. Move to next route");
        System.out.println("10. View operations summary");
        System.out.println("11. Exit");
        System.out.print("Choose an option: ");
    }

    private static void addPassenger() {
        System.out.print("\nEnter booking reference: ");
        String bookingReference = scanner.nextLine().trim();

        System.out.print("Enter passenger full name: ");
        String fullName = scanner.nextLine().trim();

        System.out.print("Enter destination: ");
        String destination = scanner.nextLine().trim();

        System.out.print("Enter priority level (Priority/Standard): ");
        String priorityLevel = scanner.nextLine().trim();

        if (!priorityLevel.equalsIgnoreCase("Priority") && !priorityLevel.equalsIgnoreCase("Standard")) {
            System.out.println("Invalid priority level. Passenger was not added.");
            return;
        }

        Passenger passenger = new Passenger(bookingReference, fullName, destination, priorityLevel);
        passengerManager.addPassenger(passenger);

        System.out.println("Passenger added successfully: " + passenger);
    }

    private static void lookupPassenger() {
        System.out.print("\nEnter booking reference: ");
        String bookingReference = scanner.nextLine().trim();

        Passenger passenger = passengerManager.findPassengerByBookingReference(bookingReference);

        if (passenger == null) {
            System.out.println("No passenger found for booking reference: " + bookingReference);
        } else {
            System.out.println("Passenger found instantly using HashMap lookup:");
            System.out.println(passenger);
        }
    }

    private static void loadLuggage() {
        try {
            System.out.print("\nEnter luggage tag: ");
            String luggageTag = scanner.nextLine().trim();

            System.out.print("Enter passenger name: ");
            String passengerName = scanner.nextLine().trim();

            System.out.print("Enter luggage weight in kg: ");
            double weightKg = Double.parseDouble(scanner.nextLine().trim());

            Luggage luggage = new Luggage(luggageTag, passengerName, weightKg);
            luggageManager.loadLuggage(luggage);
        } catch (NumberFormatException error) {
            System.out.println("Invalid weight. Please enter a numeric value.");
        }
    }

    private static void printOperationsSummary() {
        System.out.println("\n--- Operations Summary ---");
        System.out.println("Passengers waiting to board: " + passengerManager.getTotalPassengersWaiting());
        System.out.println("Luggage items in cargo hold: " + luggageManager.getLuggageCount());

        FlightRoute currentRoute = routeManager.getCurrentRoute();

        if (currentRoute == null) {
            System.out.println("Current route: No route selected");
        } else {
            System.out.println("Current route: " + currentRoute);
        }
    }
}
