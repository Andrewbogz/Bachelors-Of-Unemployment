package com.unemployed.bookingdetails;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;

public class HelloController {

    @FXML
    private Label lblPassenger, lblFlight, lblGate, lblSeat, lblBarcode;

    @FXML
    protected void handleConfirm(ActionEvent event) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Booking Confirmed");
        alert.setHeaderText(null);
        alert.setContentText("Your ticket has been generated successfully!");
        alert.showAndWait();
    }

    public void setTicketDetails(String passenger, String flight, String gate, String seat) {
        lblPassenger.setText(passenger);
        lblFlight.setText(flight);
        lblGate.setText(gate);
        lblSeat.setText(seat);
        lblBarcode.setText("▌▌▌ ▌▌ ▌▌▌ ▌▌ " + flight + " ▌▌ ▌▌▌");
    }
}
