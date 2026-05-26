package com.bhavika.flightops;

import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;
import java.util.Queue;

public class PassengerManager {
    private final Queue<Passenger> priorityBoardingQueue;
    private final Queue<Passenger> standardBoardingQueue;
    private final Map<String, Passenger> bookingLookup;

    public PassengerManager() {
        this.priorityBoardingQueue = new LinkedList<>();
        this.standardBoardingQueue = new LinkedList<>();
        this.bookingLookup = new HashMap<>();
    }

    public void addPassenger(Passenger passenger) {
        bookingLookup.put(passenger.getBookingReference(), passenger);

        if (passenger.getPriorityLevel().equalsIgnoreCase("Priority")) {
            priorityBoardingQueue.offer(passenger);
        } else {
            standardBoardingQueue.offer(passenger);
        }
    }

    public Passenger findPassengerByBookingReference(String bookingReference) {
        return bookingLookup.get(bookingReference);
    }

    public void boardNextPassenger() {
        Passenger nextPassenger;

        if (!priorityBoardingQueue.isEmpty()) {
            nextPassenger = priorityBoardingQueue.poll();
            System.out.println("Boarding PRIORITY passenger: " + nextPassenger);
        } else if (!standardBoardingQueue.isEmpty()) {
            nextPassenger = standardBoardingQueue.poll();
            System.out.println("Boarding STANDARD passenger: " + nextPassenger);
        } else {
            System.out.println("No passengers waiting to board.");
        }
    }

    public void viewBoardingQueues() {
        System.out.println("\n--- Priority Boarding Queue ---");
        if (priorityBoardingQueue.isEmpty()) {
            System.out.println("No priority passengers waiting.");
        } else {
            for (Passenger passenger : priorityBoardingQueue) {
                System.out.println(passenger);
            }
        }

        System.out.println("\n--- Standard Boarding Queue ---");
        if (standardBoardingQueue.isEmpty()) {
            System.out.println("No standard passengers waiting.");
        } else {
            for (Passenger passenger : standardBoardingQueue) {
                System.out.println(passenger);
            }
        }
    }

    public int getTotalPassengersWaiting() {
        return priorityBoardingQueue.size() + standardBoardingQueue.size();
    }
}
