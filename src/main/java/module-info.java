module com.smartwallet.dssmartwallet {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;


    opens com.smartwallet.dssmartwallet to javafx.fxml;
    exports com.smartwallet.dssmartwallet;
    opens com.smartwallet.dssmartwallet.controllers to javafx.fxml;
    exports com.smartwallet.dssmartwallet.controllers;
}