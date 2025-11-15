package com.unemployed.mutuc;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Modality;
import javafx.stage.Stage;

import java.util.List;

/**
 * Thin wrapper view that creates a modal Stage and uses SeatSelectionController for logic.
 */
public class SeatSelectionView extends Application {

    private SeatSelectionController controller;

    private Label lblSummary;
    private Label lblTotalPrice;
    private Button btnConfirm;
    private VBox vbSeatDetails;

    private Stage owner;
    private Stage stage;

    public SeatSelectionView() {
    }

    public SeatSelectionView(Stage owner) {
        this.owner = owner;
    }

    @Override
    public void start(Stage stage) {
        this.stage = stage;
        controller = new SeatSelectionController(stage);

        BorderPane root = new BorderPane();
        root.setPadding(new Insets(20));
        root.setStyle("-fx-background-color: #FAFAFA;");

        GridPane seatGrid = controller.createSeatGridPane();
        seatGrid.setAlignment(Pos.CENTER);
        seatGrid.setPadding(new Insets(0, 20, 0, 0));
        root.setCenter(seatGrid);

        Label title = new Label("Seat Overview");
        title.setFont(Font.font("Arial", FontWeight.BOLD, 24));
        HBox legend = controller.createLegend();
        VBox headerBox = new VBox(15, title, legend);
        headerBox.setAlignment(Pos.CENTER);
        headerBox.setPadding(new Insets(0, 0, 20, 0));
        root.setTop(headerBox);

        vbSeatDetails = new VBox(5);
        vbSeatDetails.setPadding(new Insets(10));
        vbSeatDetails.setStyle("-fx-background-color: #F0F0F0; -fx-border-color: #BFBFBF; -fx-border-width: 1; -fx-border-radius: 5; -fx-background-radius: 5;");
        vbSeatDetails.setMinWidth(250);

        lblSummary = new Label("Selected: 0 seats");
        lblTotalPrice = new Label("₱0.00");

        btnConfirm = new Button("Confirm Selection");
        btnConfirm.setDisable(true);
        btnConfirm.setFont(Font.font("Arial", FontWeight.BOLD, 14));
        btnConfirm.setStyle("-fx-background-color: #28a745; -fx-text-fill: white;");
        btnConfirm.setMaxWidth(Double.MAX_VALUE);
        btnConfirm.setOnAction(e -> controller.onConfirmBooking());

        controller.setNodes(lblSummary, lblTotalPrice, btnConfirm, vbSeatDetails);

        VBox rightPanel = new VBox(15, new Label("You are reserving.."), vbSeatDetails, lblSummary, lblTotalPrice, btnConfirm);
        rightPanel.setAlignment(Pos.TOP_LEFT);
        rightPanel.setPadding(new Insets(10));
        root.setRight(rightPanel);

        Scene scene = new Scene(root, 1100, 900);
        stage.setTitle("Plane Seatmap Booking");
        if (owner != null) {
            stage.initOwner(owner);
            stage.initModality(Modality.WINDOW_MODAL);
        }
        stage.setScene(scene);
        stage.showAndWait();
    }

    public List<PassengerSeat> getSelectedSeats() {
        return controller.getSelectedSeats();
    }

    // helper to run modally from other controllers
    public static List<PassengerSeat> showDialog(Stage owner) {
        SeatSelectionView view = new SeatSelectionView(owner);
        try {
            view.start(new Stage());
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return view.getSelectedSeats();
    }

}

