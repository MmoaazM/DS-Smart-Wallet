package com.smartwallet.dssmartwallet.repository.UserRepo;

import com.smartwallet.dssmartwallet.models.User;
import com.smartwallet.dssmartwallet.repository.DBconncection;

import java.util.List;

public class PostgresUserRepository implements IuserRepository {
    public PostgresUserRepository(DBconncection postgresConn) {
    }

    @Override
    public User addUser(User user) {
        System.out.println("PostgresUserRepository addUser");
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

        System.out.println("PostgresUserRepository getUsers");
        return List.of();
    }
}
