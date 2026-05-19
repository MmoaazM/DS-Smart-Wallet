package com.smartwallet.dssmartwallet.repository;

import com.smartwallet.dssmartwallet.models.User;

import java.util.List;

public class PostgresUserRepository implements IuserRepository {
    @Override
    public void addUser(User user) {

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
    public List<User> getUsers() {
        return List.of();
    }
}
