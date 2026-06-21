package com.smartwallet.dssmartwallet.repository;

import java.sql.SQLException;

public class UserRepositoryFactory {

    private static volatile IuserRepository userRepository;

    public static IuserRepository getUserRepository(DBtype curr_db) throws SQLException {

        if (userRepository == null) {

            synchronized (UserRepositoryFactory.class) {

                if (userRepository == null) {

                    DBconncection dbConn = DBfactory.createConnection(curr_db);

                    if (dbConn instanceof SqliteConnection) {
                        userRepository = new SqliteUserRepository(dbConn);
                        System.out.println(" Running on SQLite Repository!");

                    } else if (dbConn instanceof PostgresConnection) {
                        userRepository = new PostgresUserRepository(dbConn);
                        System.out.println(" Running on PostgreSQL Repository!");
                    }

                }
            }
        }
        return userRepository;
    }

}
