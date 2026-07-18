package com.smartwallet.dssmartwallet.repository;

import java.sql.Connection;
import java.sql.SQLException;

public class DBfactory {



    public static Connection createConnection(DBtype CURRENT_DB_TYPE) throws SQLException {
        switch (CURRENT_DB_TYPE) {
          case DBtype.SQLITE-> {return new SqliteConnection().getConnection();}
            case DBtype.POSTGRESQL -> {return new PostgresConnection().getConnection();}
            default -> throw new RuntimeException("Unknown DBtype: " + CURRENT_DB_TYPE);
        }
    }

}
