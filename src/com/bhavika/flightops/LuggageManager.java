package com.bhavika.flightops;

import java.util.Stack;

public class LuggageManager {
    private final Stack<Luggage> aircraftCargoHold;

    public LuggageManager() {
        this.aircraftCargoHold = new Stack<>();
    }

    public void loadLuggage(Luggage luggage) {
        aircraftCargoHold.push(luggage);
        System.out.println("Loaded luggage into cargo hold: " + luggage);
    }

    public void unloadLastLuggage() {
        if (aircraftCargoHold.isEmpty()) {
            System.out.println("Cargo hold is empty. No luggage to unload.");
            return;
        }

        Luggage unloadedLuggage = aircraftCargoHold.pop();
        System.out.println("Unloaded luggage using LIFO order: " + unloadedLuggage);
    }

    public void viewCargoHold() {
        System.out.println("\n--- Aircraft Cargo Hold Stack ---");

        if (aircraftCargoHold.isEmpty()) {
            System.out.println("No luggage currently loaded.");
            return;
        }

        for (int i = aircraftCargoHold.size() - 1; i >= 0; i--) {
            System.out.println("Stack position " + (aircraftCargoHold.size() - i) + ": " + aircraftCargoHold.get(i));
        }
    }

    public int getLuggageCount() {
        return aircraftCargoHold.size();
    }
}
