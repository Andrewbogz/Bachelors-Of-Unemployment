package com.unemployed.booking;

import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Modality;
import javafx.stage.Stage;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class PassengerDetails {
    public static void showForUser(String username) {
        Stage stage = new Stage();
        stage.initModality(Modality.APPLICATION_MODAL);
        stage.setTitle("Passenger Details - " + username);

        VBox root = new VBox(10);
        root.setPadding(new Insets(10));

        Label title = new Label("Bookings for: " + username);
        ListView<String> list = new ListView<>();
        List<String> items = new ArrayList<>();

        Path bookings = Path.of("data/bookings.csv");
        if (Files.exists(bookings)) {
            try (BufferedReader br = Files.newBufferedReader(bookings)) {
                String line;
                // try to skip header if present
                br.mark(1024);
                line = br.readLine();
                if (line == null || !line.toLowerCase().contains("username")) {
                    // header not present, reset
                    br.reset();
                }
                while ((line = br.readLine()) != null) {
                    if (line.isBlank()) continue;
                    String[] parts = line.split(",", -1);
                    // expect at least 10 columns: username,flight,departure,arrival,date,adults,children,infants,class,total
                    if (parts.length >= 10) {
                        String u = parts[0].trim();
                        if (u.equals(username)) {
                            String flight = parts[1].trim();
                            String dep = parts[2].trim();
                            String arr = parts[3].trim();
                            String date = parts[4].trim();
                            String adults = parts[5].trim();
                            String children = parts[6].trim();
                            String infants = parts[7].trim();
                            String cls = parts[8].trim();
                            String total = parts[9].trim();
                            String summary = String.format("Flight: %s %s->%s on %s | Pax A:%s C:%s I:%s | Class:%s | Total:%s",
                                    flight, dep, arr, date, adults, children, infants, cls, total);
                            items.add(summary);
                        }
                    }
                }
            } catch (IOException e) {
                items.add("Unable to read bookings: " + e.getMessage());
            }
        } else {
            items.add("No bookings found.");
        }

        list.getItems().addAll(items);

        Button close = new Button("Close");
        close.setOnAction(e -> stage.close());

        root.getChildren().addAll(title, list, close);

        stage.setScene(new Scene(root, 700, 300));
        stage.show();
    }
}
