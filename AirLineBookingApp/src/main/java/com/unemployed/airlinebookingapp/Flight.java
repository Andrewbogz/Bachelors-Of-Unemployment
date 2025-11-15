package com.unemployed.airlinebookingapp;

import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

public class Flight {
    private final StringProperty flightNumber;
    private final StringProperty departure;
    private final StringProperty arrival;
    private final StringProperty date;

    public Flight(String flightNumber, String departure, String arrival, String date) {
        this.flightNumber = new SimpleStringProperty(flightNumber);
        this.departure = new SimpleStringProperty(departure);
        this.arrival = new SimpleStringProperty(arrival);
        this.date = new SimpleStringProperty(date);
    }

    public String getFlightNumber() { return flightNumber.get(); }
    public StringProperty flightNumberProperty() { return flightNumber; }

    public String getDeparture() { return departure.get(); }
    public StringProperty departureProperty() { return departure; }

    public String getArrival() { return arrival.get(); }
    public StringProperty arrivalProperty() { return arrival; }

    public String getDate() { return date.get(); }
    public StringProperty dateProperty() { return date; }

    @Override
    public String toString() {
        return String.format("Flight %s | %s → %s | %s",
                getFlightNumber(), getDeparture(), getArrival(), getDate());
    }
}

