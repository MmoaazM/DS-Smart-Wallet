package com.smartwallet.dssmartwallet.controllers;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

import java.net.URL;
import java.util.ResourceBundle;

public class LoginPageController implements Initializable {

    @FXML private TextField emailField;
    @FXML private PasswordField passwordField;
    @FXML private Label eyeToggle;
    @FXML private Label statusLabel;
    @FXML private Button loginBtn;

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
    private void  login(){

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
}
