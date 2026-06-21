package com.smartwallet.dssmartwallet.services;

import com.smartwallet.dssmartwallet.models.User;
import com.smartwallet.dssmartwallet.repository.IuserRepository;

public class AuthenticationService {
    /// attributes
    /// get in private instance of the database to deal with
    private IuserRepository repo;

    public AuthenticationService(IuserRepository repo){
        this.repo=repo;
    }

    /// login
    public boolean login(String email,String password) {
        User user = repo.getUserByEmail(email);
        if(user == null) return false;

        if(user.getPassword().equals(password)) return true;

        return false;
    }

    /// register
    public boolean register(String name,String email,String password) {
        if(repo.getUserByEmail(email)!=null) return false;

        User newUser=new User();

        newUser.setName(name);
        newUser.setEmail(email);
        newUser.setPassword(password);

        repo.addUser(newUser);
        return true;
    }

    ///login as admin (future feature not demanded up till now)

    /// private method to hash the password to perform some security
    private String hashingPassword(String password)
    {
        return "";
    }


}
