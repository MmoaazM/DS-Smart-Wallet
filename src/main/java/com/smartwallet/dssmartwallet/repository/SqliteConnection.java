package com.smartwallet.dssmartwallet.repository;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class SqliteConnection implements DBconncection {
    private static final String URL_CONNECTION = "jdbc:sqlite:smart_wallet.db";

    @Override
    public Connection getConnection() throws SQLException {
        Connection conn = DriverManager.getConnection(URL_CONNECTION);
        try (Statement stmt = conn.createStatement()) {
            stmt.execute("PRAGMA foreign_keys = ON");
        }
        return conn;
    }
}
