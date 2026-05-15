module com.smartwallet.dssmartwallet {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.smartwallet.dssmartwallet to javafx.fxml;
    exports com.smartwallet.dssmartwallet;
}