package com.smartwallet.dssmartwallet.controllers;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

public class LoginPageController implements Initializable {

    /// Authentication Service instance here

    @FXML private TextField emailField;
    @FXML private PasswordField passwordField;
    @FXML private Label eyeToggle;
    @FXML private Label statusLabel;
    @FXML private Button loginBtn;
    @FXML private Label GoToRegister;

    @FXML private TextField toggledPassword;
    private boolean isVisible=false;

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        toggledPassword.textProperty()
                .bindBidirectional(passwordField.textProperty());

        eyeToggle.setOnMouseClicked(e -> toggleVisibility());
        loginBtn.setOnAction(e -> login());
    }

    /// Login Function here
    private void login(){
        String email = emailField.getText().trim();
        String password=passwordField.getText();

        if(email.isEmpty() || password.isEmpty()){
            showStatus("Name or Password are empty !",false);
            return;
        }

        if(!isValidEmail(email)){
            showStatus("The Email is Incorrect",false);
            return;
        }

        /// send email and password to authentication service to check

    }

    private void showStatus(String message,boolean isSuccess){
        statusLabel.setText(message);
        statusLabel.setStyle(
                "-fx-font-size: 13px; -fx-font-weight: bold; -fx-text-fill: "
                        + (isSuccess ? "#2e7d32;" : "#c62828;")
        );
    }

    private boolean isValidEmail(String email) {
        return email.contains("@") && email.contains(".");
    }

    ///--------------- change the visibility of the text in password ------------------
    private void toggleVisibility() {
        isVisible = !isVisible;

        passwordField.setVisible(!isVisible);
        passwordField.setManaged(!isVisible);
        toggledPassword.setVisible(isVisible);
        toggledPassword.setManaged(isVisible);

        eyeToggle.setText(isVisible ? "👁":"🙈" );
    }



    private void forgetPassword(){

    }


@FXML
    private void navigateToRegister() {
        try {
            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("/com/smartwallet/dssmartwallet/views/Register page.fxml")
            );
            Stage stage = (Stage) emailField.getScene().getWindow();
            stage.setScene(new Scene(loader.load()));
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
