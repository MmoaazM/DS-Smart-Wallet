package com.smartwallet.dssmartwallet.repository.TransactionsRepo;

import com.smartwallet.dssmartwallet.models.Transactions;
import com.smartwallet.dssmartwallet.repository.DBconncection;
import com.smartwallet.dssmartwallet.repository.RepositoryException;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class SQLiteTransactionsRepo implements ITransactionsRepository {

    private final DBconncection dbConnection;

    public SQLiteTransactionsRepo(DBconncection dbConnection) {
        this.dbConnection = dbConnection;
        checkStructure();
    }

    private void checkStructure() {
        String sql = "CREATE TABLE IF NOT EXISTS Transactions (" +
                "Transaction_ID INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "User_ID INTEGER NOT NULL, " +
                "Card_ID INTEGER NOT NULL, " +
                "type TEXT NOT NULL, " +
                "MoneyAmount REAL NOT NULL, " +
                "Done_at TEXT NOT NULL, " +
                "MerchantName TEXT, " +
                "FOREIGN KEY (User_ID) REFERENCES User(ID), " +
                "FOREIGN KEY (Card_ID) REFERENCES Card(Card_ID)" +
                ");";

        try (Connection conn = dbConnection.getConnection();
             Statement stmt = conn.createStatement()) {
            stmt.execute(sql);
        } catch (SQLException e) {
            throw new RepositoryException("Can't create Transactions table", e);
        }
    }

    @Override
    public Transactions addTransaction(Transactions transaction) {
        String sql = "INSERT INTO Transactions (user_id, card_id, type, money_amount, done_at, merchant_name) " +
                "VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection conn = dbConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            pstmt.setInt(1, transaction.getUserID());
            pstmt.setInt(2, transaction.getCardID());
            pstmt.setString(3, transaction.getType());
            pstmt.setDouble(4, transaction.getMoneyAmount());
            pstmt.setString(5, transaction.getDoneAt());
            pstmt.setString(6, transaction.getMerchantName());
            pstmt.executeUpdate();

            try (ResultSet keys = pstmt.getGeneratedKeys()) {
                if (keys.next()) transaction.setTransactionID(keys.getInt(1));
            }
        } catch (SQLException e) {
            throw new RepositoryException("Can't add Transaction", e);
        }
        return transaction;
    }

    @Override
    public Transactions getTransactionById(int transactionId) {
        String sql = "SELECT * FROM Transactions WHERE transaction_id = ?";
        try (Connection conn = dbConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, transactionId);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) return mapRow(rs);
            }
        } catch (SQLException e) {
            throw new RepositoryException("Can't fetch Transaction " + transactionId, e);
        }
        return null;
    }

    @Override
    public List<Transactions> getUserTransactions(int userId) {
        List<Transactions> list = new ArrayList<>();
        String sql = "SELECT * FROM Transactions WHERE user_id = ? ORDER BY done_at DESC";
        try (Connection conn = dbConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, userId);
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) list.add(mapRow(rs));
            }
        } catch (SQLException e) {
            throw new RepositoryException("Can't fetch Transactions for user " + userId, e);
        }
        return list;
    }

    @Override
    public List<Transactions> getCardTransactions(int cardId) {
        List<Transactions> list = new ArrayList<>();
        String sql = "SELECT * FROM Transactions WHERE card_id = ? ORDER BY done_at DESC";
        try (Connection conn = dbConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, cardId);
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) list.add(mapRow(rs));
            }
        } catch (SQLException e) {
            throw new RepositoryException("Can't fetch Transactions for card " + cardId, e);
        }
        return list;
    }

    private Transactions mapRow(ResultSet rs) throws SQLException {
        return new Transactions(
                rs.getInt("transaction_id"),
                rs.getInt("user_id"),
                rs.getInt("card_id"),
                rs.getString("type"),
                rs.getDouble("money_amount"),
                rs.getString("done_at"),
                rs.getString("merchant_name")
        );
    }
}