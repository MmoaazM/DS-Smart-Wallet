package com.smartwallet.dssmartwallet.services;

public class AuthenticationService {
    /// attributes
    /// get in private instance of the database to deal with


    /// login
    public boolean login(String email,String password) {
        /// search with the email in database
        ///if found check the password is correct or not

        /// if all true return true else return false

        return true;
    }

    /// register
    public boolean register(String name,String email,String password) {
        /// check with these data if this user already exist or not
        /// if found return false
        /// if not found make a new object of user with the input data and new id and send it to be saved in database then return true

        return true;
    }

    ///login as admin (future feature not demanded up till now)

    /// private method to hash the password to perform some security
    private String hashingPassword(String password)
    {
        return "";
    }


}
