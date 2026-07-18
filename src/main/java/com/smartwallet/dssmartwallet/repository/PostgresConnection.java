package com.smartwallet.dssmartwallet.repository;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.SQLFeatureNotSupportedException;

public class PostgresConnection implements DBconncection {
    private static Connection connection=null;

    @Override
    public Connection getConnection() throws SQLException {

        if (connection == null || connection.isClosed()) {

            // بيانات السيرفر وقاعدة البيانات الخاصة بالـ Smart Wallet
            String url = "jdbc:postgresql://localhost:5432/smartwallet_db";
            String user = "postgres";
            String password = "12345678"; // ⚠️ اكتب الباسورد بتاع الـ Postgres عندك هنا

            // فتح الاتصال المباشر والشرعي مع السيرفر
            connection = DriverManager.getConnection(url, user, password);
            System.out.println("Postgres connection established");

        }
        return connection;
    }
}
