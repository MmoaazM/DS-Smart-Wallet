package com.smartwallet.dssmartwallet;

import com.smartwallet.dssmartwallet.models.User;
import com.smartwallet.dssmartwallet.repository.DBtype;
import com.smartwallet.dssmartwallet.repository.IuserRepository;
import com.smartwallet.dssmartwallet.repository.SqliteUserRepository;
import com.smartwallet.dssmartwallet.repository.UserRepositoryFactory;
import com.smartwallet.dssmartwallet.models.User;
import com.smartwallet.dssmartwallet.repository.*;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;
import java.sql.SQLException;

public class SmartWalletApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException, SQLException {

        User user1 = new User("omar","123","1", "mmaro5@");
        IuserRepository user=UserRepositoryFactory.getUserRepository(DBtype.POSTGRESQL);
        //user.addUser(user1);
user.getUsers();


        FXMLLoader fxmlLoader = new FXMLLoader(SmartWalletApplication.class.getResource("views/LoginPage.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 500, 700);
        stage.setTitle("Hello!");
        stage.setScene(scene);
        stage.show();
    }
}
