package com.unemployed.bookingdetails;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class BookingConfirmation extends Application {
    @Override
    public void start(Stage stage) throws Exception {
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("BookingConfirmation.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 1000, 350);
        stage.setTitle("Booking Confirmation");
        stage.setScene(scene);
        stage.centerOnScreen(); // Center window
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}
