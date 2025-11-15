package com.unemployed.booking;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class BookingApplication extends Application {
    @Override
    public void start(Stage stage) throws Exception {
        Parent root = FXMLLoader.load(getClass().getResource("/booking/booking.fxml")); // corrected resource path
        Scene scene = new Scene(root);
        stage.setTitle("Airline Booking");
        stage.setScene(scene);
        stage.show();
    }

    // small helper to allow running from IDE / modular setups
    public static void main(String[] args) {
        launch(args);
    }
}
