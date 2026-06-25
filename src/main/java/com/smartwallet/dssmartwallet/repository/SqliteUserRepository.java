package com.smartwallet.dssmartwallet.repository;

import com.smartwallet.dssmartwallet.models.User;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class SqliteUserRepository implements IuserRepository {

    private final DBconncection dbConnection;
    private String sql;


    public SqliteUserRepository(DBconncection sqliteConn) throws SQLException {
        this.dbConnection = sqliteConn;
        checkStructure();
    }

    private void checkStructure()  {
        String sql_command = "CREATE TABLE IF NOT EXISTS users (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "username TEXT NOT NULL UNIQUE, " +
                "password TEXT NOT NULL, " +
                "email TEXT NOT NULL" +
                ");";

        try(Connection connection = dbConnection.getConnection())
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
    public User addUser(User user){

        sql = "INSERT INTO users (username, password, email) VALUES (?, ?, ?)";
        try(Connection conn = dbConnection.getConnection();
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

        return user;
    }

    @Override
    public void deleteUserbyid(int  id){

        sql = "DELETE FROM users WHERE id = ?";

        try (Connection connection = dbConnection.getConnection();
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

        try (Connection conn = dbConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, user.getName());
            pstmt.setString(2, user.getPassword());
            pstmt.setString(3, user.getEmail());
            pstmt.setInt(4, id);

            pstmt.executeUpdate();
            System.out.println("✅ User updated successfully!");
        } catch (SQLException e) {
            System.err.println("❌ Error updating user: " + e.getMessage());
        }
    }



    @Override
    public User getUserByid(int user_id) {
        String sql = "SELECT * FROM users WHERE id = ?";

        try (Connection conn = dbConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql))

        {

            pstmt.setInt(1, user_id);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    User user1 = new User();
                    user1.setID(String.valueOf(rs.getInt("id")));
                    user1.setName(rs.getString("username"));
                    user1.setPassword(rs.getString("password"));
                    user1.setEmail(rs.getString("email"));
                    System.out.println(user1);
                    return user1;
                }
            }
        } catch (SQLException e) {
            System.err.println("❌ Error fetching user by ID: " + e.getMessage());
        }
        return null;
    }

    @Override
    public User getUserByEmail(String userEmail){
        String sql = "SELECT * FROM users WHERE email = ?";

        try (Connection conn = dbConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql))
        {
            pstmt.setString(1,userEmail);

            try (ResultSet rs = pstmt.executeQuery()){
                if(rs.next()){
                    User returnedUser=new User();
                    returnedUser.setID(String.valueOf(rs.getInt("id")));
                    returnedUser.setEmail(userEmail);
                    returnedUser.setName(String.valueOf(rs.getString("username")));
                    returnedUser.setPassword(String.valueOf(rs.getString("password")));

                    return returnedUser;
                }

            }
        }catch (SQLException e){
            System.err.println("Error fetching user by ID: " + e.getMessage());
        }
        return null;
    }


    @Override
    public List<User> getUsers() {
        List<User> userList = new ArrayList<>();
        String sql = "SELECT * FROM users";

        try (Connection conn = dbConnection.getConnection();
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
        System.out.println("fetching users successfully");
        return userList;
    }
}
