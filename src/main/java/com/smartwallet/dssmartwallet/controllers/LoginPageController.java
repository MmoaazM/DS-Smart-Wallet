package com.smartwallet.dssmartwallet.controllers;

import com.smartwallet.dssmartwallet.models.User;
import com.smartwallet.dssmartwallet.repository.RepositoryException;
import com.smartwallet.dssmartwallet.repository.SqliteConnection;
import com.smartwallet.dssmartwallet.repository.UserRepo.SqliteUserRepository;
import com.smartwallet.dssmartwallet.services.AuthenticationService;
import javafx.animation.PauseTransition;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import javafx.util.Duration;
import org.kordamp.ikonli.javafx.FontIcon;


import java.io.IOException;
import java.net.URL;
import java.sql.SQLException;
import java.util.ResourceBundle;


public class LoginPageController implements Initializable {

   private AuthenticationService AuthService;

    @FXML private TextField emailField;
    @FXML private PasswordField passwordField;
    @FXML private FontIcon eyeToggle;
    @FXML private Label statusLabel;
    @FXML private Button loginBtn;
    @FXML private Label GoToRegister;

    @FXML private TextField toggledPassword;
    private boolean isVisible=false;
    private User loggedInUser;


    @Override
    public void initialize(URL location, ResourceBundle resources) {
        try {
            AuthService=new AuthenticationService(new SqliteUserRepository(new SqliteConnection()));
        } catch (RepositoryException e) {
            throw new RuntimeException(e);
        }
        toggledPassword.textProperty()
                .bindBidirectional(passwordField.textProperty());

        eyeToggle.setOnMouseClicked(e -> toggleVisibility());
        loginBtn.setOnAction(e -> handleLogin());
    }


    /// ------------------------------------------ Main login function -------------------------------------------------
    private void handleLogin(){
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

        User user=AuthService.login(email,password);
        if(user==null){
            showStatus("Sign in Failed , Email or Password is incorrect",false);
            return ;
        }
        loggedInUser=user;

        showStatus("Login Successfully ...",true);
        loginBtn.setDisable(true);

        PauseTransition pause = new PauseTransition(Duration.seconds(2));
        pause.setOnFinished(e -> navigateToHome());
        pause.play();
    }

    ///------------------------------------------- Helper Functions ----------------------------------------------------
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


    ///-------------------------------- change the visibility of the text in password ----------------------------------
    private void toggleVisibility() {
        isVisible = !isVisible;

        passwordField.setVisible(!isVisible);
        passwordField.setManaged(!isVisible);
        toggledPassword.setVisible(isVisible);
        toggledPassword.setManaged(isVisible);

        if (isVisible) {

            int caretPos = passwordField.getCaretPosition();
            toggledPassword.requestFocus();
            toggledPassword.positionCaret(caretPos);
        } else {

            int caretPos = toggledPassword.getCaretPosition();
            passwordField.requestFocus();
            passwordField.positionCaret(caretPos);
        }

        eyeToggle.setIconLiteral(isVisible ? "fas-eye" : "fas-eye-slash" );
    }



    private void forgetPassword(){

    }

/// ------------------------------- Navigations ---------------------------------------
@FXML
    private void navigateToRegister() {
        try {
            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("/com/smartwallet/dssmartwallet/views/RegisterPage.fxml")
            );
            Stage stage = (Stage) emailField.getScene().getWindow();
            boolean wasMaximized = stage.isMaximized();
            double width = stage.getWidth();
            double height = stage.getHeight();
            double x = stage.getX();
            double y = stage.getY();

            stage.setScene(new Scene(loader.load()));

            // Restore
            stage.setWidth(width);
            stage.setHeight(height);
            stage.setX(x);
            stage.setY(y);
            if (wasMaximized) {
                stage.setMaximized(true);
            }
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void navigateToHome(){
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/smartwallet/dssmartwallet/views/HomePage.fxml"));
            Parent root = loader.load();               // initialize() runs here

            HomePageController homeController = loader.getController();
            homeController.setCurrentUser(loggedInUser); // inject after load, before showing

            Stage stage = (Stage) emailField.getScene().getWindow();
            boolean wasMaximized = stage.isMaximized();
            double width = stage.getWidth(), height = stage.getHeight(), x = stage.getX(), y = stage.getY();

            stage.setScene(new Scene(root));

            stage.setWidth(width); stage.setHeight(height); stage.setX(x); stage.setY(y);
            if (wasMaximized) stage.setMaximized(true);
            stage.show();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
