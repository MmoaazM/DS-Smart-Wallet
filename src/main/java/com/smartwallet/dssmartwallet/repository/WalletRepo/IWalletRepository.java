package com.smartwallet.dssmartwallet.repository.WalletRepo;

import com.smartwallet.dssmartwallet.models.Wallet;

public interface IWalletRepository {
    Wallet addWallet(Wallet wallet);
    Wallet getWalletById(int walletId);
    Wallet getWalletByUserId(int userId);
    void updateBalance(int walletId, double newBalance);
    void deleteWallet(int walletId);
}