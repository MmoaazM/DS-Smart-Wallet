package com.smartwallet.dssmartwallet.models;

public class User {
    private String name;
    private String hashedPassword;
    private String ID;
    private String email;

    public User (String name, String hashedPassword, String ID, String email){
        this.name=name;
        this.hashedPassword=hashedPassword;
        this.ID=ID;
        this.email=email;
    }

    /// Getters
    public String getHashedPassword() {return hashedPassword;}
    public String getID() { return ID;}
    public String getName() {return name;}
    public String getEmail() { return email;}
}
