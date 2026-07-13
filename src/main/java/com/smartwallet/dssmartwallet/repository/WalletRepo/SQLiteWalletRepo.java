package com.smartwallet.dssmartwallet.repository.WalletRepo;

import com.smartwallet.dssmartwallet.models.Wallet;
import com.smartwallet.dssmartwallet.repository.DBconncection;
import com.smartwallet.dssmartwallet.repository.RepositoryException;

import java.sql.*;

public class SQLiteWalletRepo implements IWalletRepository {

    private final DBconncection dbConnection;

    public SQLiteWalletRepo(DBconncection dbConnection) {
        this.dbConnection = dbConnection;
        checkStructure();
    }

    private void checkStructure() {
        String sql = "CREATE TABLE IF NOT EXISTS Wallet (" +
                "Wallet_ID INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "User_ID INTEGER NOT NULL, " +
                "Balance REAL NOT NULL DEFAULT 0, " +
                "deleted_at TEXT DEFAULT NULL, " +
                "FOREIGN KEY (user_id) REFERENCES User(ID)" +
                ");";

        try (Connection conn = dbConnection.getConnection();
             Statement stmt = conn.createStatement()) {
            stmt.execute(sql);
        } catch (SQLException e) {
            throw new RepositoryException("Can't create Wallet table", e);
        }
    }

    @Override
    public Wallet addWallet(Wallet wallet) {
        String sql = "INSERT INTO Wallet (user_id, balance) VALUES (?, ?)";
        try (Connection conn = dbConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            pstmt.setInt(1, wallet.getUserID());
            pstmt.setDouble(2, wallet.getBalance());
            pstmt.executeUpdate();

            try (ResultSet keys = pstmt.getGeneratedKeys()) {
                if (keys.next()) wallet.setWalletID(keys.getInt(1));
            }
        } catch (SQLException e) {
            throw new RepositoryException("Can't add Wallet", e);
        }
        return wallet;
    }

    @Override
    public Wallet getWalletById(int walletId) {
        String sql = "SELECT * FROM Wallet WHERE wallet_id = ? AND deleted_at IS NULL";
        try (Connection conn = dbConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, walletId);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) return mapRow(rs);
            }
        } catch (SQLException e) {
            throw new RepositoryException("Can't fetch Wallet " + walletId, e);
        }
        return null;
    }

    @Override
    public Wallet getWalletByUserId(int userId) {
        String sql = "SELECT * FROM Wallet WHERE user_id = ? AND deleted_at IS NULL";
        try (Connection conn = dbConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, userId);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) return mapRow(rs);
            }
        } catch (SQLException e) {
            throw new RepositoryException("Can't fetch Wallet for user " + userId, e);
        }
        return null;
    }

    @Override
    public void updateBalance(int walletId, double newBalance) {
        String sql = "UPDATE Wallet SET balance = ? WHERE wallet_id = ? AND deleted_at IS NULL";
        try (Connection conn = dbConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setDouble(1, newBalance);
            pstmt.setInt(2, walletId);
            pstmt.executeUpdate();
        } catch (SQLException e) {
            throw new RepositoryException("Can't update Wallet balance", e);
        }
    }

    @Override
    public void deleteWallet(int walletId) {
        String sql = "UPDATE Wallet SET deleted_at = datetime('now') WHERE wallet_id = ?";
        try (Connection conn = dbConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, walletId);
            pstmt.executeUpdate();
        } catch (SQLException e) {
            throw new RepositoryException("Can't delete Wallet", e);
        }
    }

    private Wallet mapRow(ResultSet rs) throws SQLException {
        return new Wallet(rs.getInt("wallet_id"), rs.getInt("user_id"), rs.getDouble("balance"));
    }
}