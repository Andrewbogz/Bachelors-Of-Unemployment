package com.unemployed.booking;

import com.unemployed.airlinebookingapp.Flight;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Modality;
import javafx.stage.Stage;

import java.io.IOException;

public class BookingLauncher {
    public static void showBooking(Flight flight, String username) {
        try {
            FXMLLoader loader = new FXMLLoader(BookingLauncher.class.getResource("/booking/booking.fxml"));
            Parent root = loader.load();
            BookingController controller = (BookingController) loader.getController();
            controller.setContext(username, flight);

            Stage stage = new Stage();
            stage.initModality(Modality.APPLICATION_MODAL);
            stage.setTitle("Booking - " + username);
            stage.setScene(new Scene(root));
            stage.show();
        } catch (IOException ex) {
            ex.printStackTrace();
        }
    }
}
