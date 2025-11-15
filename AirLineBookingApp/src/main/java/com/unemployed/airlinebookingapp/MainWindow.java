package com.unemployed.airlinebookingapp;

import com.unemployed.auth.User;
import com.unemployed.auth.UserStore;
import com.unemployed.booking.BookingLauncher;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.text.Font;
import javafx.scene.text.FontPosture;
import javafx.scene.text.FontWeight;
import javafx.stage.Modality;
import javafx.stage.Stage;

import java.nio.file.Path;

public class MainWindow extends Application {

    private UserStore userStore;
    private User currentUser;

    @Override
    public void start(Stage primaryStage) {
        // initialize data folder and user store
        userStore = new UserStore(Path.of("data"));

        // show login modal; if it fails, exit app
        boolean loggedIn = showLogin(primaryStage);
        if (!loggedIn) {
            primaryStage.close();
            return;
        }

        // Header
        Label headerLabel = new Label("BOU Airlines - Logged in: " + currentUser.getUsername());
        headerLabel.setFont(Font.font("Merlin", FontWeight.BOLD, FontPosture.ITALIC, 24));
        headerLabel.setStyle("-fx-text-fill: white;");
        StackPane header = new StackPane(headerLabel);
        header.setStyle("-fx-background-color: #007BFF; -fx-padding: 20px;");

        // Dropdowns
        ComboBox<String> departureCombo = new ComboBox<>();
        departureCombo.getItems().addAll("Manila", "Tokyo", "Seoul", "Singapore", "New York");
        departureCombo.setPromptText("Select Departure");

        ComboBox<String> arrivalCombo = new ComboBox<>();
        arrivalCombo.getItems().addAll("Manila", "Tokyo", "Seoul", "Singapore", "New York");
        arrivalCombo.setPromptText("Select Arrival");

        DatePicker datePicker = new DatePicker();

        Button searchButton = new Button("Search Flights");
        Button bookButton = new Button("Book Selected Flight");

        ListView<Flight> flightList = new ListView<>();
        flightList.setPrefSize(400, 300);

        // Layout setup
        HBox searchRow = new HBox(10,
                new Label("Departure:"), departureCombo,
                new Label("Arrival:"), arrivalCombo,
                new Label("Date:"), datePicker,
                searchButton
        );
        searchRow.setAlignment(Pos.CENTER);

        VBox centerLayout = new VBox(15, searchRow, flightList, bookButton);
        centerLayout.setAlignment(Pos.CENTER);
        centerLayout.setPadding(new Insets(20));

        BorderPane root = new BorderPane();
        root.setTop(header);
        root.setCenter(centerLayout);
        root.setStyle("-fx-border-color: black; -fx-border-width: 2.5px;");

        Scene scene = new Scene(root, 800, 600);

        primaryStage.setScene(scene);
        primaryStage.setTitle("BOU Airlines");
        primaryStage.show();

        // Flight generator
        searchButton.setOnAction(e -> {
            flightList.getItems().clear();

            String departure = departureCombo.getValue();
            String arrival = arrivalCombo.getValue();
            String date = (datePicker.getValue() != null) ? datePicker.getValue().toString() : "N/A";

            if (departure == null || arrival == null) {
                Alert alert = new Alert(Alert.AlertType.WARNING, "Please select both departure and arrival locations.");
                alert.showAndWait();
                return;
            }

            for (int i = 1; i <= 10; i++) {
                String flightNumber = "BOU" + (int) (Math.random() * 900 + 100);
                Flight flight = new Flight(flightNumber, departure, arrival, date);
                flightList.getItems().add(flight);
            }
        });

        bookButton.setOnAction(e -> {
            Flight selected = flightList.getSelectionModel().getSelectedItem();
            if (selected == null) {
                Alert a = new Alert(Alert.AlertType.WARNING, "Please select a flight to book.");
                a.showAndWait();
                return;
            }
            // launch booking application and pass username via system property
            System.setProperty("currentUser", currentUser.getUsername());
            BookingLauncher.showBooking(selected, currentUser.getUsername());
        });
    }

    private boolean showLogin(Stage owner) {
        Stage dialog = new Stage();
        dialog.initOwner(owner);
        dialog.initModality(Modality.APPLICATION_MODAL);
        dialog.setTitle("Login");

        TextField tfUser = new TextField();
        tfUser.setPromptText("Username");
        PasswordField pf = new PasswordField();
        pf.setPromptText("Password");

        Button btnLogin = new Button("Login");
        Button btnCancel = new Button("Cancel");

        Label lblMsg = new Label();

        HBox buttons = new HBox(10, btnLogin, btnCancel);
        buttons.setAlignment(Pos.CENTER);

        VBox v = new VBox(10, new Label("Username:"), tfUser, new Label("Password:"), pf, lblMsg, buttons);
        v.setPadding(new Insets(15));
        v.setAlignment(Pos.CENTER);

        Scene s = new Scene(v, 320, 220);
        dialog.setScene(s);

        final boolean[] ok = {false};

        btnLogin.setOnAction(ev -> {
            String u = tfUser.getText();
            String p = pf.getText();
            if (userStore.validate(u, p)) {
                currentUser = userStore.getUser(u);
                ok[0] = true;
                dialog.close();
            } else {
                lblMsg.setText("Invalid credentials");
            }
        });

        btnCancel.setOnAction(ev -> {
            ok[0] = false;
            dialog.close();
        });

        dialog.showAndWait();
        return ok[0];
    }

    public static void main(String[] args) {
        launch(args);
    }
}
