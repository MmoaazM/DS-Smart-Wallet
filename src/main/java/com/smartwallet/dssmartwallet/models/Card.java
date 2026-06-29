package com.smartwallet.dssmartwallet.models;

public class Card {
    private int cardID;
    private int userID;
    private short lastFourDigits;
    private String type;

    public Card(int cardID, int userID, short lastFourDigits, String type) {
        this.cardID = cardID;
        this.userID = userID;
        this.lastFourDigits = lastFourDigits;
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

    public short getLastFourDigits() {
        return lastFourDigits;
    }

    public void setLastFourDigits(short lastFourDigits) {
        this.lastFourDigits = lastFourDigits;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }
}
