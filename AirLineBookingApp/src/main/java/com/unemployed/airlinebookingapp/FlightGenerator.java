package com.unemployed.airlinebookingapp;

import java.util.*;

public class FlightGenerator {

    public static List<Flight> generateFlights() {
        List<Flight> flights = new ArrayList<>();
        String[] countries = {
                "Philippines", "Japan", "South Korea", "Thailand",
                "Singapore", "Malaysia", "Indonesia", "Vietnam",
                "China", "Australia"
        };

        Random random = new Random();

        for (int i = 0; i < 50; i++) { // generate 50 flights
            String departure = countries[random.nextInt(countries.length)];
            String arrival;

            // make sure arrival ≠ departure
            do {
                arrival = countries[random.nextInt(countries.length)];
            } while (arrival.equals(departure));

            // create a readable flight number
            String flightNumber = String.format("BX%04d", 1000 + random.nextInt(9000));

            // date with zero-padded month/day
            int month = random.nextInt(12) + 1;
            int day = random.nextInt(28) + 1;
            String date = String.format("2025-%02d-%02d", month, day);

            // construct Flight(flightNumber, departure, arrival, date)
            flights.add(new Flight(flightNumber, departure, arrival, date));
        }

        return flights;
    }
}
