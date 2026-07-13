package com.smartwallet.dssmartwallet.repository.CardRepo;

import com.smartwallet.dssmartwallet.models.Card;

import java.util.HashMap;

public interface ICardRepository {
    Card getCardById(int cardId);
    HashMap<String,Card> getUserCards(String userId);
    void deleteCard(int cardId);
    void updateCard(int cardId,Card newCard);
    void addCard(Card card);
}
