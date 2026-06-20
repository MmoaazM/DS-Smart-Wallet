package com.smartwallet.dssmartwallet.repository;

public class DBfactory {



    public static DBconncection createConnection(DBtype CURRENT_DB_TYPE) {
        switch (CURRENT_DB_TYPE) {
          case DBtype.SQLITE-> {return new SqliteConnection();} // بيعمل implements للـ Interface
            case DBtype.POSTGRESQL -> {return new PostgresConnection();}   // بيعمل implements للـ Interface
            default -> throw new RuntimeException("Unknown DBtype: " + CURRENT_DB_TYPE);
        }
    }

}
