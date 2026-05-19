package com.smartwallet.dssmartwallet;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class SmartWalletApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(SmartWalletApplication.class.getResource("views/Login Page.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 500, 700); // match your FXML prefWidth/prefHeight
        stage.setTitle("BitPocket");
        stage.setResizable(false); // optional: lock the window size completely
        stage.setScene(scene);
        stage.show();
    }
}
