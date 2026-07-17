package com.smartwallet.dssmartwallet.services.DashboardServices;

import com.smartwallet.dssmartwallet.models.Card;
import com.smartwallet.dssmartwallet.models.Transactions;
import com.smartwallet.dssmartwallet.repository.CardRepo.ICardRepository;
import com.smartwallet.dssmartwallet.repository.TransactionsRepo.ITransactionsRepository;

import java.util.HashMap;
import java.util.List;

public class FetchDataService {
    private ICardRepository cardsRepo;
    private ITransactionsRepository transactionsRepo;

    public FetchDataService(ICardRepository cardsRepo,ITransactionsRepository transactionsRepo){
        this.cardsRepo=cardsRepo;
        this.transactionsRepo=transactionsRepo;
    }

    public HashMap<String, Card>getCardsByUserId(int userId){
        return cardsRepo.getUserCards(userId);
    }
    public List<Transactions> getTransactionsByUserId(int userId){
        return transactionsRepo.getUserTransactions(userId);
    }
}
