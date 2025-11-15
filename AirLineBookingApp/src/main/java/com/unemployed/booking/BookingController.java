package com.unemployed.booking;

import com.unemployed.airlinebookingapp.Flight;
import javafx.beans.value.ChangeListener;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.HashMap;
import java.util.Map;

public class BookingController {

    @FXML
    private Spinner<Integer> spAdults, spChildren, spInfants;
    @FXML
    private ComboBox<String> cbFareClass;
    @FXML
    private Label lblTotalPrice;
    @FXML
    private VBox summaryBox;
    @FXML
    private javafx.scene.control.Button btnSeatSelection;

    private final Map<String, Double> classMultiplier = new HashMap<>();

    // base price in PHP for economy one-way
    private final double basePricePHP = 5000.0; // example avg price for locals

    private String username;
    private Flight flight;

    @FXML
    public void initialize() {
        // setup class multipliers
        classMultiplier.put("Economy", 1.0);
        classMultiplier.put("Premium Economy", 1.4);
        classMultiplier.put("Business", 2.2);
        classMultiplier.put("First Class", 3.0);

        // passenger spinners
        spAdults.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(0, 10, 1));
        spChildren.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(0, 10, 0));
        spInfants.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(0, 10, 0));

        // fare class
        ObservableList<String> fareClasses = FXCollections.observableArrayList("Economy", "Premium Economy", "Business", "First Class");
        cbFareClass.setItems(fareClasses);
        cbFareClass.getSelectionModel().selectFirst();

        updateTotalPrice();

        // update total whenever relevant controls change
        ChangeListener<Object> recalc = (o, oldV, newV) -> updateTotalPrice();
        spAdults.valueProperty().addListener(recalc);
        spChildren.valueProperty().addListener(recalc);
        spInfants.valueProperty().addListener(recalc);
        cbFareClass.valueProperty().addListener(recalc);
    }

    public void setContext(String username, Flight flight) {
        this.username = username;
        this.flight = flight;
    }

    @FXML
    private void onConfirmPassengers(ActionEvent event) {
        // simplified summary: no flight segments, only passengers and class
        summaryBox.getChildren().clear();

        int tickets = computeTickets();
        Label p = new Label("Passengers: Adults=" + spAdults.getValue() + ", Children=" + spChildren.getValue() + ", Infants=" + spInfants.getValue() + " | Tickets=" + tickets);
        summaryBox.getChildren().add(p);

        String fare = cbFareClass.getValue();
        summaryBox.getChildren().add(new Label("Class: " + fare));

        summaryBox.getChildren().add(new Label("Total Price: " + lblTotalPrice.getText()));

        // write booking to CSV
        try {
            Path d = Path.of("data");
            if (!Files.exists(d)) Files.createDirectories(d);
            Path bookings = d.resolve("bookings.csv");
            if (!Files.exists(bookings)) {
                String header = "username,flight,departure,arrival,date,adults,children,infants,class,total,seat" + System.lineSeparator();
                Files.writeString(bookings, header, StandardOpenOption.CREATE_NEW);
            } else {
                // ensure header has 'seat'
                java.util.List<String> lines = Files.readAllLines(bookings);
                if (!lines.isEmpty() && !lines.get(0).toLowerCase().contains("seat")) {
                    lines.set(0, lines.get(0) + ",seat");
                    Files.write(bookings, lines);
                }
            }

            String line = String.join(",",
                    username,
                    flight.getFlightNumber(),
                    flight.getDeparture(),
                    flight.getArrival(),
                    flight.getDate(),
                    String.valueOf(spAdults.getValue()),
                    String.valueOf(spChildren.getValue()),
                    String.valueOf(spInfants.getValue()),
                    cbFareClass.getValue(),
                    lblTotalPrice.getText().replace("₱",""),
                    "" /* seat empty when not selected */) + System.lineSeparator();
            Files.writeString(bookings, line, StandardOpenOption.APPEND);
        } catch (IOException ex) {
            ex.printStackTrace();
        }
    }

    @FXML
    private void onSeatSelection(ActionEvent event) {
        // open seat selection modal and get selected seats
        Stage owner = (Stage) lblTotalPrice.getScene().getWindow();
        java.util.List<com.unemployed.mutuc.PassengerSeat> seats = com.unemployed.mutuc.SeatSelectionView.showDialog(owner);
        if (seats == null || seats.isEmpty()) return;

        // write seat info to bookings.csv: append seat numbers as a semicolon-separated list in a new column 'seat'
        try {
            Path d = Path.of("data");
            if (!Files.exists(d)) Files.createDirectories(d);
            Path bookings = d.resolve("bookings.csv");
            if (!Files.exists(bookings)) {
                String header = "username,flight,departure,arrival,date,adults,children,infants,class,total,seat" + System.lineSeparator();
                Files.writeString(bookings, header, StandardOpenOption.CREATE_NEW);
            } else {
                // ensure header has 'seat'
                java.util.List<String> lines = Files.readAllLines(bookings);
                if (!lines.isEmpty() && !lines.get(0).toLowerCase().contains("seat")) {
                    lines.set(0, lines.get(0) + ",seat");
                    Files.write(bookings, lines);
                }
            }

            String seatList = String.join(";", seats.stream().map(s -> s.getSeatModel().getSeatNumber()).toArray(String[]::new));
            String line = String.join(",",
                    username,
                    flight.getFlightNumber(),
                    flight.getDeparture(),
                    flight.getArrival(),
                    flight.getDate(),
                    String.valueOf(spAdults.getValue()),
                    String.valueOf(spChildren.getValue()),
                    String.valueOf(spInfants.getValue()),
                    cbFareClass.getValue(),
                    lblTotalPrice.getText().replace("₱",""),
                    seatList
            ) + System.lineSeparator();
            Files.writeString(bookings, line, StandardOpenOption.APPEND);

         } catch (IOException ex) {
             ex.printStackTrace();
         }
     }

    @FXML
    public void onShowPassengers() {
        PassengerDetails.showForUser(username);
    }

    private int computeTickets() {
        // automatic tickets: adults + children (infants typically don't get their own ticket)
        return spAdults.getValue() + spChildren.getValue();
    }

    private boolean validateBeforeSearch() {
        // simplified validation: ensure at least one passenger (excluding infants)
        if (computeTickets() <= 0 && spInfants.getValue() <= 0) {
            showAlert("Validation", "Please add at least one passenger.");
            return false;
        }
        return true;
    }

    private void showAlert(String title, String text) {
        Alert a = new Alert(Alert.AlertType.WARNING, text, ButtonType.OK);
        a.setHeaderText(null);
        a.setTitle(title);
        a.showAndWait();
    }

    private void updateTotalPrice() {
        String fare = cbFareClass.getValue();
        double m = classMultiplier.getOrDefault(fare, 1.0);
        int tickets = computeTickets();

        double paxFactor = spAdults.getValue() + spChildren.getValue() * 0.75 + spInfants.getValue() * 0.5;

        double segments = 1.0; // flights removed; keep single segment by default
        double distanceFactor = 1.0; // no origin/destination logic

        double total = basePricePHP * m * paxFactor * Math.max(1, tickets) * segments * distanceFactor;
        // format PHP with peso symbol and comma grouping
        lblTotalPrice.setText("₱" + String.format("%,.2f", total));
    }

}
