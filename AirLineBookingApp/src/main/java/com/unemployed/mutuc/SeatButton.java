package com.unemployed.mutuc;

import javafx.scene.control.Button;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;

public class SeatButton extends Button {
    private final AirlineSeat seatModel;
    private final SeatSelectionController controller;
    private boolean selected = false;

    public SeatButton(AirlineSeat seatModel, SeatSelectionController controller) {
        super(seatModel.getSeatNumber());
        this.seatModel = seatModel;
        this.controller = controller;
        updateStyle();
        setOnAction(e -> controller.onSeatClick(this));
    }

    public AirlineSeat getSeatModel() { return seatModel; }

    public void toggleSelect() {
        this.selected = !this.selected;
        updateStyle();
    }

    private void updateStyle() {
        if (seatModel.isBooked()) {
            setStyle("-fx-background-color: #BFBFBF; -fx-text-fill: black;");
            setDisable(true);
        } else if (selected) {
            setStyle("-fx-background-color: #0078D7; -fx-text-fill: white;");
        } else {
            setStyle("-fx-background-color: #F0F0F0; -fx-text-fill: black;");
        }
    }
}

