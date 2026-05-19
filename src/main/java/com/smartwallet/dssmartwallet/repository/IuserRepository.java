package com.smartwallet.dssmartwallet.repository;
import com.smartwallet.dssmartwallet.models.User;
import java.util.List;

public interface IuserRepository {
    void addUser(User user);
    void deleteUserbyid(int id);
    void updateUserbyid(int id, User user);
    User getUserByid(int id);
    List<User> getUsers();
}
