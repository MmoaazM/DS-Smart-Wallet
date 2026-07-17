package com.smartwallet.dssmartwallet.repository.CardRepo;

import com.smartwallet.dssmartwallet.models.Card;
import com.smartwallet.dssmartwallet.repository.DBconncection;
import com.smartwallet.dssmartwallet.repository.RepositoryException;

import java.sql.*;
import java.util.HashMap;

public class SQLiteCardRepo implements ICardRepository{
    private final DBconncection dBconnection;
    public SQLiteCardRepo(DBconncection dBconncection) throws SQLException{
        this.dBconnection=dBconncection;
        checkStructure();
    }


    private void checkStructure() throws SQLException {
        String sql_command = "CREATE TABLE IF NOT EXISTS Card (" +
                "card_id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "user_id INTEGER NOT NULL, " +
                "digits INTEGER NOT NULL, " +
                "type TEXT NOT NULL, " +
                "deleted_at TEXT DEFAULT NULL, " +
                "FOREIGN KEY (user_id) REFERENCES User(ID)" +
                ");";

        try (Connection connection = dBconnection.getConnection();
             Statement statement = connection.createStatement()) {
            statement.execute(sql_command);

        } catch (RepositoryException e) {
            throw new RepositoryException("Couldn't Create Card Table",e);
        }
    }

    private Card mapRow(ResultSet rs) throws SQLException {
        return new Card(rs.getInt("card_id"), rs.getInt("user_id"), rs.getString("digits"), rs.getString("type"));
    }

    @Override
    public Card getCardById(int cardId) {
        String sql="SELECT * FROM Card WHERE card_id=? AND deleted_at IS NULL";
        try(Connection connection= dBconnection.getConnection();
            PreparedStatement statement=connection.prepareStatement(sql)){
            statement.setInt(1,cardId);
            try(ResultSet rs = statement.executeQuery()){
                if(rs.next()) return mapRow(rs);
            }
        }catch(SQLException e){
            throw new RepositoryException("Couldn't Fetch Card By ID",e);
        }
        return null;
    }

    @Override
    public HashMap<String, Card> getUserCards(int userId) {
        HashMap<String, Card> cards = new HashMap<>();
        String sql = "SELECT * FROM Card WHERE user_id = ? AND deleted_at IS NULL";
        try (Connection conn = dBconnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, Integer.parseInt(String.valueOf(userId)));
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    Card card = mapRow(rs);
                    cards.put(String.valueOf(card.getCardID()), card);
                }
            }
        } catch (SQLException e) {
            throw new RepositoryException("Can't fetch Cards for user " + userId, e);
        }
        return cards;
    }

    @Override
    public void deleteCard(int cardId) {
        String sql = "UPDATE Card SET deleted_at = datetime('now') WHERE card_id = ?";
        try (Connection conn = dBconnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, cardId);
            pstmt.executeUpdate();
        } catch (SQLException e) {
            throw new RepositoryException("Can't delete Card", e);
        }
    }

    @Override
    public void updateCard(int cardId, Card newCard) {
        String sql = "UPDATE Card SET digits = ?, type = ? WHERE card_id = ? AND deleted_at IS NULL";
        try (Connection conn = dBconnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, newCard.getDigits());
            pstmt.setString(2, newCard.getType());
            pstmt.setInt(3, cardId);
            pstmt.executeUpdate();
        } catch (SQLException e) {
            throw new RepositoryException("Can't update Card", e);
        }
    }

    @Override
    public void addCard(Card card) {
        String sql = "INSERT INTO Card (user_id, digits, type) VALUES (?, ?, ?)";
        try (Connection conn = dBconnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            pstmt.setInt(1, card.getUserID());
            pstmt.setString(2, card.getDigits());
            pstmt.setString(3, card.getType());
            pstmt.executeUpdate();

            try (ResultSet keys = pstmt.getGeneratedKeys()) {
                if (keys.next()) card.setCardID(keys.getInt(1));
            }
        } catch (SQLException e) {
            throw new RepositoryException("Can't add Card", e);
        }
    }
}
