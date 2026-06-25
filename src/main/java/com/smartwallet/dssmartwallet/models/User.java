package com.smartwallet.dssmartwallet.models;

public class User {
    private String name;
    private String Password;
    private String ID;
    private String email;

    public User (String name, String hashedPassword, String ID, String email){
        this.name=name;
        this.Password=hashedPassword;
        this.ID=ID;
        this.email=email;
    }

    @Override
    public String toString() {
        return "User{" +
                "name='" + name + '\'' +
                ", Password='" + Password + '\'' +
                ", ID='" + ID + '\'' +
                ", email='" + email + '\'' +
                '}';
    }

    public User() {
    }

    /// Getters
    public String getPassword() {return Password;}
    public String getID() { return ID;}
    public String getName() {return name;}
    public String getEmail() { return email;}

    ///seters
    public void setName(String name) {this.name = name;}
    public void setPassword(String password) {this.Password = password;}
    public void setID(String ID) {this.ID = ID;}
    public void setEmail(String email) {this.email = email;}

}
