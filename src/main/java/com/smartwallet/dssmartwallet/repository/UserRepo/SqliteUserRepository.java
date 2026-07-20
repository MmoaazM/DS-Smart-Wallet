package com.smartwallet.dssmartwallet.repository.UserRepo;

import com.smartwallet.dssmartwallet.models.User;
import com.smartwallet.dssmartwallet.repository.DBconncection;
import com.smartwallet.dssmartwallet.repository.RepositoryException;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class SqliteUserRepository implements IuserRepository {

    private final DBconncection dbConnection;
    private String sql;


    public SqliteUserRepository(DBconncection sqliteConn) {
        this.dbConnection = sqliteConn;
        checkStructure();
    }

    private void checkStructure()  {
        String sql_command = "CREATE TABLE IF NOT EXISTS User (" +
                "ID INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "Email TEXT UNIQUE NOT NULL," +
                "UserName TEXT NOT NULL," +
                "Password TEXT NOT NULL," +
                "deleted_at TEXT DEFAULT NULL"+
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

        sql = "INSERT INTO User (email, username, password) VALUES (?, ?, ?)";
        try(Connection conn = dbConnection.getConnection();
            PreparedStatement pstatement = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS))
        {
            pstatement.setString(1,user.getEmail());
            pstatement.setString(2,user.getName());
            pstatement.setString(3,user.getPassword());

            pstatement.execute();
            System.out.println("user added successfully");//to check the adding process

        }
        catch (SQLException e)
        {
            throw new RepositoryException("Can't Add User",e);
        }

        return user;
    }

    @Override
    public void deleteUserbyid(int  id){

        sql = "UPDATE User SET deleted_at=datetime('now') WHERE ID = ?";

        try (Connection connection = dbConnection.getConnection();
             PreparedStatement pstatement = connection.prepareStatement(sql)) {
            pstatement.setInt(1, id);
            pstatement.executeUpdate();
            System.out.println("user deleted successfully");

        } catch (SQLException e) {

            throw new RepositoryException("Can't delete User",e);
        }
    }

    @Override
    public void updateUserbyid(int  id, User user) {
        String sql = "UPDATE User SET email = ?, username = ?, password = ? WHERE id = ? AND deleted_at IS NULL";

        try (Connection conn = dbConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, user.getEmail());
            pstmt.setString(2, user.getName());
            pstmt.setString(3, user.getPassword());
            pstmt.setInt(4, id);

            pstmt.executeUpdate();
            System.out.println("✅ User updated successfully!");
        } catch (SQLException e) {
            throw new RepositoryException("Can't update User",e);
        }
    }



    @Override
    public User getUserByid(int user_id) {
        String sql = "SELECT * FROM User WHERE id = ? AND deleted_at IS NULL";

        try (Connection conn = dbConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql))

        {

            pstmt.setInt(1, user_id);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    User user1 = new User();
                    user1.setID(String.valueOf(rs.getInt("id")));
                    user1.setEmail(rs.getString("email"));
                    user1.setName(rs.getString("username"));
                    user1.setPassword(rs.getString("password"));
                    System.out.println(user1);
                    return user1;
                }
            }
        } catch (SQLException e) {
            throw new RepositoryException("Can't fetch User"+user_id,e);
        }
        return null;
    }

    @Override
    public User getUserByEmail(String userEmail){
        String sql = "SELECT * FROM User WHERE email = ? AND deleted_at IS NULL";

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
        }catch (SQLException e) {
            throw new RepositoryException("Can't find User" + userEmail, e);
        }
        return null;
    }


    @Override
    public List<User> getUsers() {
        List<User> userList = new ArrayList<>();
        String sql = "SELECT * FROM User WHERE deleted_at IS NULL";

        try (Connection conn = dbConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                User user = new User();
                user.setID(String.valueOf(rs.getInt("id")));
                user.setEmail(rs.getString("email"));
                user.setName(rs.getString("username"));
                user.setPassword(rs.getString("password"));
                userList.add(user);
            }
        } catch (SQLException e) {
            throw new RepositoryException("Can't fetch User lists",e);
        }
        System.out.println("fetching users successfully");
        return userList;
    }
}
