package com.unemployed.mutuc;

import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.shape.Rectangle;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.geometry.Pos;
import javafx.scene.control.Alert.AlertType;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class SeatSelectionController {

    private final Map<String, Double> baseClassPrice = Map.of(
            "Economy", 5000.0,
            "Premium Economy", 5000.0 * 1.4,
            "Business", 5000.0 * 2.2,
            "First Class", 5000.0 * 3.0
    );
    private final Map<String, Double> passengerMultiplier = Map.of(
            "Adult", 1.0,
            "Child", 0.75,
            "Infant", 0.5
    );

    private final List<PassengerSeat> shoppingCart = new ArrayList<>();
    private boolean wasConfirmed = false;
    private final Stage stage;

    private Label lblSummary;
    private Label lblTotalPrice;
    private Button btnConfirm;
    private VBox vbSeatDetails;

    public SeatSelectionController(Stage stage) {
        this.stage = stage;
    }

    public void setNodes(Label lblSummary, Label lblTotalPrice, Button btnConfirm, VBox vbSeatDetails) {
        this.lblSummary = lblSummary;
        this.lblTotalPrice = lblTotalPrice;
        this.btnConfirm = btnConfirm;
        this.vbSeatDetails = vbSeatDetails;
    }

    public void onSeatClick(SeatButton clickedButton) {
        AirlineSeat seatModel = clickedButton.getSeatModel();
        if (seatModel.isBooked()) return;

        PassengerSeat cartItem = null;
        for (PassengerSeat item : shoppingCart) {
            if (item.getSeatModel() == seatModel) {
                cartItem = item; break;
            }
        }

        if (cartItem != null) {
            shoppingCart.remove(cartItem);
            clickedButton.toggleSelect();
        } else {
            String passengerType = promptForPassengerType();
            if (passengerType != null) {
                double basePrice = baseClassPrice.get(seatModel.getSeatClass());
                double multiplier = passengerMultiplier.get(passengerType);
                double finalPrice = basePrice * multiplier;
                PassengerSeat newItem = new PassengerSeat(seatModel, passengerType, finalPrice);
                shoppingCart.add(newItem);
                clickedButton.toggleSelect();
            }
        }
        updateSummaryAndPrice();
    }

    private String promptForPassengerType() {
        List<String> choices = List.of("Adult", "Child", "Infant");
        ChoiceDialog<String> dialog = new ChoiceDialog<>("Adult", choices);
        dialog.setTitle("Select Passenger Type");
        dialog.setHeaderText("Who is this seat for?");
        dialog.setContentText("Select passenger type:");
        Optional<String> result = dialog.showAndWait();
        return result.orElse(null);
    }

    private void updateSummaryAndPrice() {
        vbSeatDetails.getChildren().clear();
        double total = 0.0;
        for (PassengerSeat item : shoppingCart) {
            String seatInfo = String.format("%s (%s, %s) - ₱%,.2f",
                    item.getSeatModel().getSeatNumber(),
                    item.getSeatModel().getSeatClass(),
                    item.getPassengerType(),
                    item.getPrice()
            );
            vbSeatDetails.getChildren().add(new Label(seatInfo));
            total += item.getPrice();
        }
        lblSummary.setText("Selected: " + shoppingCart.size() + " seat(s)");
        lblTotalPrice.setText(String.format("₱%,.2f", total));
        btnConfirm.setDisable(shoppingCart.isEmpty());
    }

    public void onConfirmBooking() {
        for (PassengerSeat item : shoppingCart) {
            SeatInventory.bookSeat(item.getSeatModel().getSeatNumber());
        }
        this.wasConfirmed = true;
        Alert alert = new Alert(AlertType.INFORMATION);
        alert.setTitle("Booking Confirmed");
        alert.setHeaderText("Your seats have been booked!");
        alert.setContentText("Total price: " + lblTotalPrice.getText());
        alert.showAndWait();
        stage.close();
    }

    public List<PassengerSeat> getSelectedSeats() {
        if (wasConfirmed) return this.shoppingCart;
        return new ArrayList<>();
    }

    // Expose some helpers for building the view
    public GridPane createSeatGridPane() {
        GridPane grid = new GridPane();
        grid.setHgap(8);
        grid.setVgap(8);

        int rows = SeatInventory.getRows();
        int cols = SeatInventory.getCols();
        String[] headers = SeatInventory.COLUMN_NAMES;

        for (int c = 0; c < cols; c++) grid.add(createHeaderLabel(headers[c]), c, 0);

        AirlineSeat[][] seatLayout = SeatInventory.getSeatLayout();
        for (int r = 0; r < rows; r++) {
            int gridRow = r + 1;
            if (r == SeatInventory.EXIT_ROW_1 || r == SeatInventory.EXIT_ROW_2) {
                Label exitLabel = createExitRowLabel();
                grid.add(exitLabel, 0, gridRow, cols, 1);
                continue;
            }
            for (int c = 0; c < cols; c++) {
                if (c >= 3 && c <= 4) {
                    if (c == 3) grid.add(createHeaderLabel(String.valueOf(r + 1)), c, gridRow);
                    continue;
                }
                AirlineSeat seat = seatLayout[r][c];
                if (seat != null) {
                    SeatButton button = new SeatButton(seat, this);
                    grid.add((javafx.scene.Node)button, c, gridRow);
                }
            }
        }

        int footerRow = rows + 1;
        for (int c = 0; c < cols; c++) grid.add(createHeaderLabel(headers[c]), c, footerRow);

        return grid;
    }

    private Label createHeaderLabel(String text) {
        Label label = new Label(text);
        label.setFont(Font.font("Arial", FontWeight.BOLD, 14));
        label.setPrefSize(45, 35);
        label.setAlignment(Pos.CENTER);
        label.setTextFill(Color.DARKSLATEBLUE);
        return label;
    }

    private Label createExitRowLabel() {
        Label label = new Label("E M E R G E N C Y   E X I T");
        label.setFont(Font.font("Arial", FontWeight.BOLD, 16));
        label.setTextFill(Color.WHITE);
        label.setStyle("-fx-background-color: #c9302c; -fx-padding: 10;");
        label.setAlignment(Pos.CENTER);
        label.setMaxWidth(Double.MAX_VALUE);
        return label;
    }

    public HBox createLegend() {
        HBox legendBox = new HBox(15);
        legendBox.setAlignment(Pos.CENTER);
        legendBox.getChildren().addAll(
                createLegendItem("#0078D7", "Selected"),
                createLegendItem("#BFBFBF", "Booked"),
                createLegendItem("#F0F0F0", "Economy"),
                createLegendItem("#90EE90", "Premium"),
                createLegendItem("#C6E2FF", "Business"),
                createLegendItem("#FFD700", "First Class")
        );
        return legendBox;
    }

    private HBox createLegendItem(String color, String text) {
        HBox itemBox = new HBox(5);
        itemBox.setAlignment(Pos.CENTER);
        Rectangle rect = new Rectangle(15, 15);
        rect.setStyle("-fx-fill: " + color + "; -fx-stroke: #444444; -fx-stroke-width: 1;");
        itemBox.getChildren().addAll(rect, new Label(text));
        return itemBox;
    }

}
