package com.smartwallet.dssmartwallet.repository;

import com.smartwallet.dssmartwallet.models.User;

import java.sql.*;
import java.util.List;

public class PostgresUserRepository implements IuserRepository {

   private Connection dbConnection ;


    public PostgresUserRepository(Connection postgresConn) throws SQLException {
        this.dbConnection = postgresConn;
        checkStructure();
        String dbType = dbConnection.getMetaData().getDatabaseProductName();
        System.out.println("ℹ️ Connected successfully to: " + dbType);


    }


    private void checkStructure()  {
        String sql_command = "CREATE TABLE IF NOT EXISTS postgressusers (" +
                "id SERIAL PRIMARY KEY, " +
                "username VARCHAR(50) NOT NULL UNIQUE, " +
                "password VARCHAR(255) NOT NULL, " +
                "email VARCHAR(100) NOT NULL" +
                ");";

        try (Statement statement = dbConnection.createStatement()) {
            statement.execute(sql_command);
        } catch (SQLException e) {
            System.out.println("❌ Postgres Structure Error: " + e.getMessage());
        }


    }


    @Override

    public User addUser(User user) {
        String sqlcommand = "INSERT INTO smartwallet_db.public.postgressusers (username, password, email) VALUES (?, ?, ?)";

        try (PreparedStatement preparedStatement = dbConnection.prepareStatement(sqlcommand)) {

            preparedStatement.setString(1, user.getName());
            preparedStatement.setString(2, user.getPassword());
            preparedStatement.setString(3, user.getEmail());

            preparedStatement.executeUpdate();
            System.out.println("PostgresUserRepository addUser: User inserted successfully!");

        } catch (SQLException e) {
            System.out.println("❌ Error inside addUser: " + e.getMessage());
        }

        return user;
    }

    @Override
    public void deleteUserbyid(int id) {
        System.out.println("PostgresUserRepository deleteUserbyid");
    }

    @Override
    public void updateUserbyid(int id , User user) {
        System.out.println("PostgresUserRepository updateUserbyid");
    }




    @Override
    public User getUserByid(int id) {
        System.out.println("PostgresUserRepository getUserByid");
        return null;
    }

    @Override
    public User getUserByEmail(String userEmail) {return null;}

    @Override
    public List<User> getUsers() {
        String sql_command = "SELECT id, username, email FROM smartwallet_db.public.postgressusers";

        try (PreparedStatement pst = dbConnection.prepareStatement(sql_command);
             ResultSet rs = pst.executeQuery()) { // 💡 بنستخدم executeQuery هنا

            System.out.println("--- Users List from PostgreSQL ---");

            // 💡 الـ loop دي بتلف على كل اليوزرز اللي في الجدول صف صف
            while (rs.next()) {
                int id = rs.getInt("id");
                String username = rs.getString("username");
                String email = rs.getString("email");

                // 🚀 الطباعة الفعليّة في الـ Console
                System.out.println("ID: " + id + " | Username: " + username + " | Email: " + email);
            }
            System.out.println("---------------------------------");

        } catch (SQLException e) {
            throw new RuntimeException("❌ Error fetching users: " + e.getMessage(), e);
        }
        return List.of();
    }
}
