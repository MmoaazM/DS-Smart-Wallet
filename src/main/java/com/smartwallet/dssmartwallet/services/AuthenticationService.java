package com.smartwallet.dssmartwallet.services;

import com.smartwallet.dssmartwallet.models.User;
import com.smartwallet.dssmartwallet.repository.UserRepo.IuserRepository;
import org.mindrot.jbcrypt.BCrypt;
public class AuthenticationService {
    /// attributes
    /// get in private instance of the database to deal with
    private IuserRepository repo;

    public AuthenticationService(IuserRepository repo){
        this.repo=repo;
    }

    /// login
    public User login(String email,String password) {
        User user = repo.getUserByEmail(email);
        if(user == null) return null;

        if(!BCrypt.checkpw(password,user.getPassword())){
            return null;
        }
        return user;
    }

    /// register
    public boolean register(String name,String email,String password) {
        if(repo.getUserByEmail(email)!=null) return false;

        User newUser=new User();

        newUser.setName(name);
        newUser.setEmail(email);
        newUser.setPassword(hashingPassword(password));

        repo.addUser(newUser);
        return true;
    }

    ///login as admin (future feature not demanded up till now)

    /// private method to hash the password to perform some security
    private String hashingPassword(String password)
    {
        return BCrypt.hashpw(password,BCrypt.gensalt(12));
    }


}
