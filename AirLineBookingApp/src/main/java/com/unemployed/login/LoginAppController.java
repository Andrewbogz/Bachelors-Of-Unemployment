package com.unemployed.login;

import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class LoginAppController {
    @FXML
    private Label welcomeText;

    @FXML
    protected void onHelloButtonClick() {
        welcomeText.setText("Welcome to JavaFX Application!");
    }
}
