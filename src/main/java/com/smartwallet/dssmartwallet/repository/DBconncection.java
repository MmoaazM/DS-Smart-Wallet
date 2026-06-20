package com.smartwallet.dssmartwallet.repository;

import java.sql.Connection;
import java.sql.SQLException;

public interface DBconncection {
    Connection getConnection() throws SQLException;
}
