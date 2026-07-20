package com.smartwallet.dssmartwallet.models;

public class Card {
    private int cardID;
    private int userID;
    private String Digits;
    private String type;

    public Card(int cardID, int userID, String Digits, String type) {
        this.cardID = cardID;
        this.userID = userID;
        this.Digits = Digits;
        this.type = type;
    }

    public int getCardID() {
        return cardID;
    }

    public void setCardID(int cardID) {
        this.cardID = cardID;
    }

    public int getUserID() {
        return userID;
    }

    public void setUserID(int userID) {
        this.userID = userID;
    }

    public String getDigits() {
        return Digits;
    }

    public void setDigits(String Digits) {
        this.Digits = Digits;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }
}
