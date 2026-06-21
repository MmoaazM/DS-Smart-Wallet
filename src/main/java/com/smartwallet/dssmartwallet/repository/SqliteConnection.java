package com.smartwallet.dssmartwallet.repository;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class SqliteConnection implements DBconncection {
    private static final String URL_CONNECTION = "jdbc:sqlite:smart_wallet.db";

    @Override
    public Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL_CONNECTION);
    }
}
