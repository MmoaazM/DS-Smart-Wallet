package com.smartwallet.dssmartwallet.repository;
import com.smartwallet.dssmartwallet.models.User;

import java.sql.SQLException;
import java.util.List;

public interface IuserRepository {
    User addUser(User user) throws SQLException;
    void deleteUserbyid(int id);
    void updateUserbyid(int id, User user);
    User getUserByid(int id);
    User getUserByEmail(String userEmail);
    List<User> getUsers();
}
