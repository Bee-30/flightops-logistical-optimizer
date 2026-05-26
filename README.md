# FlightOps Logistical Optimizer

A Java-based airline operations simulator inspired by passenger management systems and real-world airport logistical workflows.

This project demonstrates how core data structures can be applied to simulate operational processes such as passenger boarding, luggage loading, booking-reference verification and continuous flight route management.

## Tech Stack

- Java
- Object-Oriented Programming
- Queue
- Stack
- HashMap
- LinkedList
- Java Collections Framework

## Features

- Passenger boarding simulation using Queues
- Priority and standard boarding lanes
- Luggage cargo-hold simulation using Stack-based LIFO processing
- Instant booking-reference lookup using HashMap
- Continuous flight route loop using LinkedList
- Operations summary dashboard
- Modular Java class design
- Package-based project structure
- Input validation for user entries

## Project Structure

```text
src/
└── com/
    └── bhavika/
        └── flightops/
            ├── Main.java
            ├── Passenger.java
            ├── Luggage.java
            ├── FlightRoute.java
            ├── PassengerManager.java
            ├── LuggageManager.java
            ├── RouteManager.java
            └── SampleData.java
```

## How to Run

```bash
cd src
javac com/bhavika/flightops/*.java
java com.bhavika.flightops.Main
```

## Example Menu

```text
FLIGHTOPS LOGISTICAL OPTIMIZER
Java | Queue | Stack | HashMap | LinkedList

1. Add passenger to boarding queue
2. View boarding queues
3. Board next passenger
4. Find passenger by booking reference
5. Load luggage into aircraft cargo hold
6. Unload last luggage from cargo hold
7. View aircraft cargo hold
8. View continuous flight route loop
9. Move to next route
10. View operations summary
11. Exit
```

## Skills Demonstrated

- Java programming
- Object-Oriented Programming
- Queue-based workflow modelling
- Stack-based LIFO processing
- HashMap lookup design
- LinkedList route simulation
- Modular class design
- Problem solving
- Input validation

## CV Description

**FlightOps Logistical Optimizer | Java, Queue, Stack, HashMap, LinkedList**  
Developed a Java-based airline operations simulator inspired by passenger management systems and real-world airport logistical workflows. Modelled luggage processing systems using Stack-based LIFO structures and passenger boarding flows using Queues. Implemented booking-reference lookup functionality using HashMaps for efficient data retrieval. Applied LinkedLists to simulate continuous route and flight processing workflows. Designed modular Java classes using Object-Oriented Programming principles.

## Future Improvements

- Add flight delay management
- Add seat allocation logic
- Add file-based passenger import
- Add GUI using JavaFX
- Add unit tests with JUnit
- Add database support for passenger and flight records
