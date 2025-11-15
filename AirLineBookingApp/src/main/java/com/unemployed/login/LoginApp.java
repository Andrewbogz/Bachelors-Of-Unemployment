package com.unemployed.login;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Modality;
import javafx.stage.Stage;

import java.io.IOException;

public class LoginApp extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(LoginApp.class.getResource("hello-view.fxml"));

        Stage ErrWin = new Stage();
        Stage EMailErr = new Stage();

        Button Submit = new Button("Log-In");
        Button Exit = new Button("Exit");

        TextField FName = new TextField();
        TextField LName = new TextField();
        TextField Email = new TextField();
        PasswordField Pass = new PasswordField();

        Label FN = new Label("First Name");
        Label LN = new Label("Last Name");
        Label EM = new Label("Email");
        Label PS = new Label("Password");

        FName.setPrefWidth(20);

        HBox Buttons = new HBox();
        Buttons.getChildren().addAll(Submit, Exit);
        Buttons.setAlignment(Pos.CENTER);
        Buttons.setSpacing(100);

        VBox vbox = new VBox();
        VBox First = new VBox();
        VBox Last = new VBox();
        VBox Mail = new VBox();
        VBox PWord = new VBox();
        vbox.setSpacing(12);
        vbox.setPadding(new Insets(15, 10, 10, 15));
        vbox.setAlignment(Pos.CENTER);
        Scene scene = new Scene(vbox, 620, 340);

        First.getChildren().addAll(FN, FName);
        Last.getChildren().addAll(LN, LName);
        Mail.getChildren().addAll(EM, Email);
        PWord.getChildren().addAll(PS, Pass);

        Submit.setOnAction(e -> {

            if(FName.getText().isEmpty() || LName.getText().isEmpty() ||
                    Email.getText().isEmpty() || Pass.getText().isEmpty()){
                ErrWin.initModality(Modality.APPLICATION_MODAL);
                ErrWin.setTitle("Fill the Boxes");

                VBox ErrW = new VBox();
                ErrW.setSpacing(15);
                Button ok = new Button("OK");

                Label MissingLabel = new Label("Please fill the Boxes");
                ErrW.getChildren().addAll(MissingLabel, ok);

                ErrW.setAlignment(Pos.CENTER);
                ok.setOnAction(e2 ->ErrWin.close());

                Scene ErrorWindow = new Scene(ErrW, 500, 150);
                ErrWin.setScene(ErrorWindow);
                ErrWin.showAndWait();
                return;
            } else if (!Email.getText().endsWith("@gmail.com"))
            {
                EMailErr.initModality(Modality.APPLICATION_MODAL);
                EMailErr.setTitle("Enter a valid Email");

                VBox EMW = new VBox();
                EMW.setSpacing(15);
                Button EmailOK = new Button("OK");

                Label MissingLabel = new Label("Please enter a valid Email");
                EMW.getChildren().addAll(MissingLabel, EmailOK);

                EMW.setAlignment(Pos.CENTER);
                EmailOK.setOnAction(e3 ->EMailErr.close());

                Scene EmailError = new Scene(EMW, 500, 150);
                EMailErr.setScene(EmailError);
                EMailErr.show();
                return;
            } else  {
                // continue from here
            }


        });

        vbox.getChildren().addAll(First, Last, Mail, PWord, Buttons);

        stage.setTitle("Log-In");
        stage.setScene(scene);
        stage.show();

    }
}
