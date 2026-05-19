package com.smartwallet.dssmartwallet.repository;

import com.smartwallet.dssmartwallet.models.User;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class SqliteUserRepository implements IuserRepository {

    private String sql;
    //connection
    private static final String URL_connection="JDBC:sqlite:smart_wallet.db";


    public SqliteUserRepository() throws SQLException {
        // checking if structure is exist
        checkStructure();
    }

    private void checkStructure()  {
        String sql_command = "CREATE TABLE IF NOT EXISTS users (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "username TEXT NOT NULL UNIQUE, " +
                "password TEXT NOT NULL UNIQUE, " +
                "email TEXT NOT NULL" +
                ");";

        try(Connection connection = DriverManager.getConnection(URL_connection))
        {
        Statement statement = connection.createStatement();
        statement.execute(sql_command);
        }
        catch (SQLException e)
        {
            System.out.println(e.getMessage());;
        }


    }

    @Override
    public void addUser(User user) {

        sql = "INSERT INTO users (username, password, email) VALUES (?, ?, ?)";
        try(Connection conn = DriverManager.getConnection(URL_connection);
            PreparedStatement pstatement = conn.prepareStatement(sql))
        {
            pstatement.setString(1,user.getName());
            pstatement.setString(2,user.getPassword());
            pstatement.setString(3,user.getEmail());

            pstatement.execute();
            System.out.println("user added successfully");//to check the adding process

        }
        catch (SQLException e)
        {
            System.err.println(" Error updating user: " + e.getMessage());
        }

    }

    @Override
    public void deleteUserbyid(int  id) {
        sql = "DELETE FROM users WHERE id = ?";

        try (Connection connection = DriverManager.getConnection(URL_connection);
             PreparedStatement pstatement = connection.prepareStatement(sql)) {
            pstatement.setInt(1, id);
            pstatement.executeUpdate();
            System.out.println("user deleted successfully");

        } catch (SQLException e) {

            System.out.println("error deleting user" + e.getMessage());
        }
    }

    @Override
    public void updateUserbyid(int  id, User user) {
        String sql = "UPDATE users SET username = ?, password = ?, email = ? WHERE id = ?";

        try (Connection conn = DriverManager.getConnection(URL_connection);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, user.getName());
            pstmt.setString(2, user.getPassword());
            pstmt.setString(3, user.getEmail());
            pstmt.setInt(4, user.getID());

            pstmt.executeUpdate();
            System.out.println("✅ User updated successfully!");
        } catch (SQLException e) {
            System.err.println("❌ Error updating user: " + e.getMessage());
        }
    }

    @Override
    public User getUserByid(int id) {
        String sql = "SELECT * FROM users WHERE id = ?";

        try (Connection conn = DriverManager.getConnection(URL_connection);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, id);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    User user = new User();
                    user.setID(String.valueOf(rs.getInt("id")));
                    user.setName(rs.getString("username"));
                    user.setPassword(rs.getString("password"));
                    user.setEmail(rs.getString("email"));
                    return user;
                }
            }
        } catch (SQLException e) {
            System.err.println("❌ Error fetching user by ID: " + e.getMessage());
        }
        return null;
    }

    @Override
    public List<User> getUsers() {
        List<User> userList = new ArrayList<>();
        String sql = "SELECT * FROM users";

        try (Connection conn = DriverManager.getConnection(URL_connection);
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                User user = new User();
                user.setID(String.valueOf(rs.getInt("id")));
                user.setName(rs.getString("username"));
                user.setPassword(rs.getString("password"));
                user.setEmail(rs.getString("email"));
                userList.add(user);
            }
        } catch (SQLException e) {
            System.err.println(" Error fetching users list: " + e.getMessage());
        }
        return userList;
    }
}
