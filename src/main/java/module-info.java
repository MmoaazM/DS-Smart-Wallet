module com.smartwallet.dssmartwallet {
    requires javafx.controls;
    requires javafx.fxml;
    requires org.kordamp.ikonli.javafx;
    requires org.kordamp.ikonli.fontawesome5;
    requires java.desktop;
    requires java.sql;
    requires jbcrypt;

    opens com.smartwallet.dssmartwallet to javafx.fxml;
    exports com.smartwallet.dssmartwallet;
    opens com.smartwallet.dssmartwallet.controllers to javafx.fxml;
    exports com.smartwallet.dssmartwallet.controllers;
}