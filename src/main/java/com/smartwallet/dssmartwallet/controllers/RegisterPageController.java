package com.smartwallet.dssmartwallet.controllers;

import com.smartwallet.dssmartwallet.repository.RepositoryException;
import com.smartwallet.dssmartwallet.repository.SqliteConnection;
import com.smartwallet.dssmartwallet.repository.UserRepo.SqliteUserRepository;
import com.smartwallet.dssmartwallet.services.AuthenticationService;
import javafx.animation.PauseTransition;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Scene;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.stage.Stage;
import javafx.util.Duration;
import org.kordamp.ikonli.javafx.FontIcon;

import java.io.IOException;
import java.net.URL;
import java.sql.SQLException;
import java.util.ResourceBundle;

public class RegisterPageController implements Initializable {

    @FXML private TextField nameField;
    @FXML private TextField emailField;
    @FXML private PasswordField passwordField;
    @FXML private PasswordField confirmPasswordField;
    @FXML private Button registerBtn;
    @FXML private Label statusLabel;
    @FXML private TextField toggledPassword;
    @FXML private TextField toggledConfirmPassword;
    @FXML private FontIcon eyeToggle1;
    @FXML private FontIcon eyeToggle2;

    private AuthenticationService authService;

    private boolean isVisiblePassword=false;
    private boolean isVisibleConfirmPassword=false;


    @Override
    public void initialize(URL location, ResourceBundle resources) {
        try {
            authService=new AuthenticationService(new SqliteUserRepository(new SqliteConnection()));
        } catch (RepositoryException e) {
            throw new RuntimeException(e);
        }

        toggledPassword.textProperty().bindBidirectional(passwordField.textProperty());
        toggledConfirmPassword.textProperty().bindBidirectional(confirmPasswordField.textProperty());

        registerBtn.setOnAction(e->handleRegister());
        eyeToggle1.setOnMouseClicked(e->togglePassword());
        eyeToggle2.setOnMouseClicked(e->toggleConfirmPassword());
    }

    private void handleRegister(){
        String name=nameField.getText().trim();
        String email=emailField.getText().trim();
        String password =passwordField.getText();
        String confirmPassword = confirmPasswordField.getText();

        if(name.isEmpty() || email.isEmpty() || password.isEmpty() || confirmPassword.isEmpty()){
            showStatus("There is an empty field",false);
            return;
        }
        if(!validEmail(email)){
            showStatus("The Email is invalid",false);
            return;
        }
        if(!password.equals(confirmPassword)){
            showStatus("Please make sure the 2 Password are identical",false);
            return ;
        }
        if(!authService.register(name,email,password)){
            showStatus("The Account is already exist",false);
            return;
        }
        showStatus("Register succeeded ...",true);
        registerBtn.setDisable(true);

        PauseTransition pause = new PauseTransition(Duration.seconds(2));
        pause.setOnFinished(e -> navigateToHome());
        pause.play();

    }

    private void showStatus(String message,boolean isSuccess){
        statusLabel.setText(message);
        statusLabel.setStyle(
                "-fx-font-size: 13px; -fx-font-weight: bold; -fx-text-fill: "
                        + (isSuccess ? "#2e7d32;" : "#c62828;")
        );
    }

    private boolean validEmail(String email){
        return email.contains("@") && email.contains(".");
    }
    @FXML
    private void navigateToHome()
    {
        try{
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/smartwallet/dssmartwallet/views/LoginPage.fxml"));
            Stage stage = (Stage)nameField.getScene().getWindow();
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

        }catch(IOException e){
            e.printStackTrace();
        }
    }
    @FXML
    private void navigateToLogin(){
        try{
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/smartwallet/dssmartwallet/views/LoginPage.fxml"));
            Stage stage = (Stage)nameField.getScene().getWindow();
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

        }catch(IOException e){
            e.printStackTrace();
        }
    }

    private void togglePassword(){
        isVisiblePassword=!isVisiblePassword;

        passwordField.setVisible(!isVisiblePassword);
        passwordField.setManaged(!isVisiblePassword);
        toggledPassword.setVisible(isVisiblePassword);
        toggledPassword.setManaged(isVisiblePassword);

        if (isVisiblePassword) {
            // لما ننتقل للحقل المكشوف
            int caretPos = passwordField.getCaretPosition();
            toggledPassword.requestFocus();
            toggledPassword.positionCaret(caretPos);
        } else {
            // لما نرجع للحقل المخفي
            int caretPos = toggledPassword.getCaretPosition();
            passwordField.requestFocus();
            passwordField.positionCaret(caretPos);
        }

        eyeToggle1.setIconLiteral(isVisiblePassword ? "fas-eye" : "fas-eye-slash" );
    }

    private void toggleConfirmPassword(){
        isVisibleConfirmPassword=!isVisibleConfirmPassword;

        confirmPasswordField.setVisible(!isVisibleConfirmPassword);
        confirmPasswordField.setManaged(!isVisibleConfirmPassword);
        toggledConfirmPassword.setVisible(isVisibleConfirmPassword);
        toggledConfirmPassword.setManaged(isVisibleConfirmPassword);

        if (isVisibleConfirmPassword) {
            // لما ننتقل للحقل المكشوف
            int caretPos = confirmPasswordField.getCaretPosition();
            toggledConfirmPassword.requestFocus();
            toggledConfirmPassword.positionCaret(caretPos);
        } else {
            // لما نرجع للحقل المخفي
            int caretPos = toggledConfirmPassword.getCaretPosition();
            confirmPasswordField.requestFocus();
            confirmPasswordField.positionCaret(caretPos);
        }

        eyeToggle2.setIconLiteral(isVisibleConfirmPassword ? "fas-eye" : "fas-eye-slash");
    }
}
