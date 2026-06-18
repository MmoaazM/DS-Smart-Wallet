package com.smartwallet.dssmartwallet.repository;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.SQLFeatureNotSupportedException;

public class PostgresConnection implements DBconncection {
    @Override
    public Connection getConnection() throws SQLException {
        throw new SQLFeatureNotSupportedException("PostgreSQL connection is not configured yet");
    }
}
