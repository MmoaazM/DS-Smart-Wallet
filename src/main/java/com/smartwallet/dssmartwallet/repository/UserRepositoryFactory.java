package com.smartwallet.dssmartwallet.repository;

import java.sql.Connection;
import java.sql.SQLException;

public class UserRepositoryFactory {

    private static volatile IuserRepository sqliteInstance;
    private static volatile IuserRepository postgresInstance;


    public static IuserRepository getUserRepository(DBtype type) throws SQLException {

        Connection dbConn = DBfactory.createConnection(type);

        if (type == DBtype.SQLITE) {

            if (sqliteInstance == null) {
                synchronized (UserRepositoryFactory.class) {

                    if (sqliteInstance == null) {
                        sqliteInstance = new SqliteUserRepository(dbConn);
                    }
                }
            }
            return sqliteInstance;
        }
        else if (type == DBtype.POSTGRESQL) {
            if (postgresInstance == null) {
                synchronized (UserRepositoryFactory.class) {
                    if (postgresInstance == null) {
                        postgresInstance = new PostgresUserRepository( dbConn);
                    }
                }
            }
            return postgresInstance;
        }
        throw new IllegalArgumentException("Unknown Database Type!");
    }

}





