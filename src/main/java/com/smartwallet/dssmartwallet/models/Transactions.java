package com.smartwallet.dssmartwallet.models;

public class Transactions {
    private int transactionID;
    private int userID;
    private int cardID;
    private String type;                 /// VISA - CIB - etc
    private double moneyAmount;
    private String doneAt;
    private String merchantName;

    public Transactions(int transactionID, int userID, int cardID, String type, double moneyAmount, String doneAt, String merchantName) {
        this.transactionID = transactionID;
        this.userID = userID;
        this.cardID = cardID;
        this.type = type;
        this.moneyAmount = moneyAmount;
        this.doneAt = doneAt;
        this.merchantName = merchantName;
    }

    public int getTransactionID() {
        return transactionID;
    }

    public void setTransactionID(int transactionID) {
        this.transactionID = transactionID;
    }

    public int getUserID() {
        return userID;
    }

    public void setUserID(int userID) {
        this.userID = userID;
    }

    public int getCardID() {
        return cardID;
    }

    public void setCardID(int cardID) {
        this.cardID = cardID;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public double getMoneyAmount() {
        return moneyAmount;
    }

    public void setMoneyAmount(double moneyAmount) {
        this.moneyAmount = moneyAmount;
    }

    public String getDoneAt() {
        return doneAt;
    }

    public void setDoneAt(String doneAt) {
        this.doneAt = doneAt;
    }

    public String getMerchantName() {
        return merchantName;
    }

    public void setMerchantName(String merchantName) {
        this.merchantName = merchantName;
    }
}
