package com.smartwallet.dssmartwallet.repository.UserRepo;

import com.smartwallet.dssmartwallet.repository.DBconncection;
import com.smartwallet.dssmartwallet.repository.DBfactory;
import com.smartwallet.dssmartwallet.repository.DBtype;

import java.sql.SQLException;

public class UserRepositoryFactory {

    private static volatile IuserRepository sqliteInstance;
    private static volatile IuserRepository postgresInstance;


    public static IuserRepository getUserRepository(DBtype type) throws SQLException {

        DBconncection dbConn = DBfactory.createConnection(type);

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
                        postgresInstance = new PostgresUserRepository(dbConn);
                    }
                }
            }
            return postgresInstance;
        }
        throw new IllegalArgumentException("Unknown Database Type!");
    }

}





