package com.smartwallet.dssmartwallet.repository;

import com.smartwallet.dssmartwallet.models.User;

import java.util.List;

public class PostgresUserRepository implements IuserRepository {
    public PostgresUserRepository(DBconncection postgresConn) {
    }

    @Override
    public User addUser(User user) {

        return user;
    }

    @Override
    public void deleteUserbyid(int id) {

    }

    @Override
    public void updateUserbyid(int id , User user) {

    }




    @Override
    public User getUserByid(int id) {
        return null;
    }

    @Override
    public User getUserByEmail(String userEmail) {return null;}

    @Override
    public List<User> getUsers() {
        return List.of();
    }
}
