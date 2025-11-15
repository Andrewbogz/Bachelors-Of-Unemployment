package com.unemployed.airlinebookingapp;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;

import java.time.LocalDate;
import java.util.*;

public class MainWindowController {

    @FXML private ComboBox<String> departureCombo;
    @FXML private ComboBox<String> arrivalCombo;
    @FXML private DatePicker datePicker;
    @FXML private TableView<Flight> flightsTable;
    @FXML private TableColumn<Flight, String> colFlightNum, colDeparture, colArrival, colDate;

    private final ObservableList<Flight> allFlights = FXCollections.observableArrayList();
    private final ObservableList<Flight> filteredFlights = FXCollections.observableArrayList();

    private final String[] locations = {
            "Philippines", "Japan", "South Korea", "Australia", "Singapore",
            "Malaysia", "Thailand", "Vietnam", "China", "Indonesia"
    };

    @FXML
    public void initialize() {
        // Setup combo boxes
        departureCombo.setItems(FXCollections.observableArrayList(locations));
        arrivalCombo.setItems(FXCollections.observableArrayList(locations));

        // Bind table columns
        colFlightNum.setCellValueFactory(data -> data.getValue().flightNumberProperty());
        colDeparture.setCellValueFactory(data -> data.getValue().departureProperty());
        colArrival.setCellValueFactory(data -> data.getValue().arrivalProperty());
        colDate.setCellValueFactory(data -> data.getValue().dateProperty());

        // Generate flights using FlightGenerator
        allFlights.addAll(FlightGenerator.generateFlights());
        filteredFlights.setAll(allFlights);
        flightsTable.setItems(filteredFlights);
    }

    @FXML
    private void searchFlights() {
        filteredFlights.clear();
        String dep = departureCombo.getValue();
        String arr = arrivalCombo.getValue();
        LocalDate date = datePicker.getValue();

        for (Flight f : allFlights) {
            boolean match = true;
            if (dep != null && !f.getDeparture().equals(dep)) match = false;
            if (arr != null && !f.getArrival().equals(arr)) match = false;
            if (date != null && !f.getDate().equals(date.toString())) match = false;
            if (match) filteredFlights.add(f);
        }
    }
}
