package com.smartwallet.dssmartwallet.repository.TransactionsRepo;

import com.smartwallet.dssmartwallet.models.Transactions;

import java.util.List;

public interface ITransactionsRepository {
    Transactions addTransaction(Transactions transaction);
    Transactions getTransactionById(int transactionId);
    List<Transactions> getUserTransactions(int userId);
    List<Transactions> getCardTransactions(int cardId);
    void deleteTransaction(int transactionId);
}