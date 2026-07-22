package com.smartwallet.dssmartwallet.controllers;

import com.smartwallet.dssmartwallet.models.Card;
import com.smartwallet.dssmartwallet.models.Transactions;
import com.smartwallet.dssmartwallet.models.User;
import com.smartwallet.dssmartwallet.models.Wallet;
import com.smartwallet.dssmartwallet.repository.CardRepo.ICardRepository;
import com.smartwallet.dssmartwallet.repository.CardRepo.SQLiteCardRepo;
import com.smartwallet.dssmartwallet.repository.DBconncection;
import com.smartwallet.dssmartwallet.repository.DBfactory;
import com.smartwallet.dssmartwallet.repository.DBtype;
import com.smartwallet.dssmartwallet.repository.RepositoryException;
import com.smartwallet.dssmartwallet.repository.TransactionsRepo.ITransactionsRepository;
import com.smartwallet.dssmartwallet.repository.TransactionsRepo.SQLiteTransactionsRepo;
import com.smartwallet.dssmartwallet.repository.WalletRepo.IWalletRepository;
import com.smartwallet.dssmartwallet.repository.WalletRepo.SQLiteWalletRepo;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Region;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.shape.Circle;
import org.kordamp.ikonli.javafx.FontIcon;

import java.net.URL;
import java.sql.SQLException;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.ResourceBundle;

public class HomePageController implements Initializable {

    /// ── Header ──
    @FXML private StackPane notificationBtn;

    /// ── Balance card ──
    @FXML private Label balanceWholeLabel;
    @FXML private Label balanceDecimalLabel;
    @FXML private Label percentChangeLabel;

    /// ── Quick actions ──
    @FXML private StackPane sendBtn;
    @FXML private StackPane receiveBtn;
    @FXML private StackPane billsBtn;
    @FXML private StackPane topUpBtn;

    /// ── Cards ──
    @FXML private HBox cardsContainer;
    @FXML private Label viewAllCardsLink;

    /// ── Transactions ──
    @FXML private VBox transactionsContainer;
    @FXML private Label historyLink;

    /// ── Bottom nav ──
    @FXML private StackPane navHomeBtn;
    @FXML private StackPane navHistoryBtn;
    @FXML private StackPane navCardsBtn;
    @FXML private StackPane navSettingsBtn;

    /// ── Repositories ──
    private IWalletRepository walletRepository;
    private ICardRepository cardRepository;
    private ITransactionsRepository transactionsRepository;


    private static final int RECENT_TRANSACTIONS_LIMIT = 5;
    private User currentUser;
    private Wallet currentWallet;
    private List<Card> userCards;
    private List<Transactions> recentTransactions;




    @Override
    public void initialize(URL location, ResourceBundle resources) {
        initRepositories();
        bindActions();
    }

    private void initRepositories() {
        try {
            DBconncection dbConnection = DBfactory.createConnection(DBtype.SQLITE);
            walletRepository = new SQLiteWalletRepo(dbConnection);
            cardRepository = new SQLiteCardRepo(dbConnection);
            transactionsRepository = new SQLiteTransactionsRepo(dbConnection);
        } catch (SQLException e) {
            throw new RepositoryException("Couldn't initialize repositories for HomePage", e);
        }
    }

    public void setCurrentUser(User user){
        this.currentUser=user;
        loadWalletData();
        loadCards();
        loadTransactions();

        renderBalance();
        renderCards();
        renderTransactions();
    }

    /// ------------------------------------------ Data loading (placeholder) -------------------------------------------
    private void loadWalletData() {
        int userId = Integer.parseInt(currentUser.getID());
        Wallet wallet = walletRepository.getWalletByUserId(userId);

        if (wallet == null) {
            wallet = walletRepository.addWallet(new Wallet(0, userId, 0.0));
        }
        currentWallet = wallet;
    }

    private void loadCards() {
        int userId = Integer.parseInt(currentUser.getID());
        userCards = new ArrayList<>(cardRepository.getUserCards(String.valueOf(userId)).values());
    }

    private void loadTransactions() {
        int userId = Integer.parseInt(currentUser.getID());
        List<Transactions> allTransactions = transactionsRepository.getUserTransactions(userId);

        recentTransactions = allTransactions.stream()
                .sorted(Comparator.comparing(Transactions::getDoneAt).reversed())
                .limit(RECENT_TRANSACTIONS_LIMIT)
                .toList();

    }

    /// ------------------------------------------ Rendering ----------------------------------------------------------
    private void renderBalance() {
        NumberFormat wholeFormatter = NumberFormat.getIntegerInstance(Locale.US);
        double balance = currentWallet.getBalance();

        long wholePart = (long) balance;
        int centsPart = (int) Math.round((balance - wholePart) * 100);

        balanceWholeLabel.setText("$" + wholeFormatter.format(wholePart));
        balanceDecimalLabel.setText(String.format(".%02d", centsPart));

        double percentChange = 2.4; // TODO: compute from historical wallet snapshots
        percentChangeLabel.setText(String.format("%+.1f%%", percentChange));
    }

    private void renderCards() {
        cardsContainer.getChildren().clear();
        boolean first = true;
        for (Card card : userCards) {
            cardsContainer.getChildren().add(buildCardView(card, first));
            first = false;
        }
    }

    private VBox buildCardView(Card card, boolean isPrimary) {
        VBox cardBox = new VBox();
        cardBox.setSpacing(0);
        cardBox.getStyleClass().add(isPrimary ? "card-view-primary" : "card-view-secondary");
        cardBox.setPrefWidth(240);
        cardBox.setPrefHeight(150);

        // top row: contactless icon + PRIMARY badge
        HBox topRow = new HBox();
        topRow.setAlignment(Pos.CENTER_LEFT);
        FontIcon contactless = new FontIcon("fas-wifi");
        contactless.setIconSize(16);
        contactless.setIconColor(javafx.scene.paint.Color.web(isPrimary ? "white" : "#3b35c3"));
        contactless.setRotate(90);

        Region spacerTop = new Region();
        HBox.setHgrow(spacerTop, javafx.scene.layout.Priority.ALWAYS);

        Label badge = new Label(isPrimary ? "PRIMARY" : card.getType());
        badge.getStyleClass().add(isPrimary ? "card-primary-badge" : "card-secondary-badge");

        topRow.getChildren().addAll(contactless, spacerTop, badge);

        Region middleSpacer = new Region();
        VBox.setVgrow(middleSpacer, javafx.scene.layout.Priority.ALWAYS);

        // masked card number
        Label numberLabel = new Label(String.format("••••  ••••  ••••  %s", card.getDigits().substring(card.getDigits().length() - 4)));
        numberLabel.getStyleClass().add(isPrimary ? "card-number-text" : "card-number-text-dark");

        // bottom row: holder name + brand dots
        HBox bottomRow = new HBox();
        bottomRow.setAlignment(Pos.CENTER_LEFT);
        bottomRow.setSpacing(8);

        Label holderLabel = new Label(currentUser.getName() != null ? currentUser.getName().toUpperCase() : "");
        holderLabel.getStyleClass().add(isPrimary ? "card-holder-text" : "card-holder-text-dark");

        Region spacerBottom = new Region();
        HBox.setHgrow(spacerBottom, javafx.scene.layout.Priority.ALWAYS);

        StackPane brandDots = new StackPane();
        Circle redCircle = new Circle(9);
        redCircle.getStyleClass().add("card-brand-dot-red");
        Circle greenCircle = new Circle(9);
        greenCircle.getStyleClass().add("card-brand-dot-green");
        greenCircle.setTranslateX(11);
        brandDots.getChildren().addAll(redCircle, greenCircle);

        bottomRow.getChildren().addAll(holderLabel, spacerBottom, brandDots);

        cardBox.getChildren().addAll(topRow, middleSpacer, numberLabel, bottomRow);
        return cardBox;
    }

    private void renderTransactions() {
        transactionsContainer.getChildren().clear();
        for (Transactions t : recentTransactions) {
            transactionsContainer.getChildren().add(buildTransactionRow(t));
        }
    }

    private HBox buildTransactionRow(Transactions t) {
        HBox row = new HBox();
        row.getStyleClass().add("transaction-row");
        row.setSpacing(12);
        row.setAlignment(Pos.CENTER_LEFT);

        StackPane iconCircle = new StackPane();
        FontIcon icon = new FontIcon(pickIconFor(t.getMerchantName()));
        icon.setIconSize(15);
        icon.setIconColor(javafx.scene.paint.Color.web(pickIconColorFor(t.getMerchantName())));
        iconCircle.getChildren().add(icon);
        iconCircle.getStyleClass().add("transaction-icon-circle");

        VBox textCol = new VBox(2);
        Label title = new Label(t.getMerchantName());
        title.getStyleClass().add("transaction-title");
        Label subtitle = new Label(t.getDoneAt());
        subtitle.getStyleClass().add("transaction-subtitle");
        textCol.getChildren().addAll(title, subtitle);

        Region spacer = new Region();
        HBox.setHgrow(spacer, javafx.scene.layout.Priority.ALWAYS);

        VBox amountCol = new VBox(4);
        amountCol.setAlignment(Pos.CENTER_RIGHT);

        boolean isIncome = t.getMoneyAmount() > 0;
        Label amount = new Label((isIncome ? "+" : "-") + "$" + String.format("%,.2f", Math.abs(t.getMoneyAmount())));
        amount.getStyleClass().add(isIncome ? "transaction-amount-positive" : "transaction-amount-negative");
        amountCol.getChildren().add(amount);

        if (isIncome) {
            Label statusBadge = new Label("Completed");
            statusBadge.getStyleClass().add("transaction-status-badge");
            amountCol.getChildren().add(statusBadge);
        }

        row.getChildren().addAll(iconCircle, textCol, spacer, amountCol);
        row.setPadding(new Insets(14));
        return row;
    }

    private String pickIconFor(String merchantName) {
        String name = merchantName.toLowerCase();
        if (name.contains("salary") || name.contains("deposit")) return "fas-money-bill-wave";
        if (name.contains("cafe") || name.contains("restaurant") || name.contains("food")) return "fas-utensils";
        if (name.contains("store") || name.contains("shop") || name.contains("apple")) return "fas-shopping-bag";
        return "fas-receipt";
    }

    private String pickIconColorFor(String merchantName) {
        String name = merchantName.toLowerCase();
        if (name.contains("salary") || name.contains("deposit")) return "#2e7d32";
        if (name.contains("cafe") || name.contains("restaurant") || name.contains("food")) return "#6b46e5";
        return "#3b35c3";
    }

    /// ------------------------------------------ Actions / Navigation --------------------------------------------------
    private void bindActions() {
        sendBtn.setOnMouseClicked(e -> handleSend());
        receiveBtn.setOnMouseClicked(e -> handleReceive());
        billsBtn.setOnMouseClicked(e -> handleBills());
        topUpBtn.setOnMouseClicked(e -> handleTopUp());

        viewAllCardsLink.setOnMouseClicked(e -> handleViewAllCards());
        historyLink.setOnMouseClicked(e -> handleViewHistory());

        notificationBtn.setOnMouseClicked(e -> handleNotifications());

        navHomeBtn.setOnMouseClicked(e -> setActiveNav(navHomeBtn));
        navHistoryBtn.setOnMouseClicked(e -> setActiveNav(navHistoryBtn));
        navCardsBtn.setOnMouseClicked(e -> setActiveNav(navCardsBtn));
        navSettingsBtn.setOnMouseClicked(e -> setActiveNav(navSettingsBtn));
    }

    private void handleSend() {
        // TODO: navigate to SendMoneyPage.fxml
    }

    private void handleReceive() {
        // TODO: navigate to ReceiveMoneyPage.fxml
    }

    private void handleBills() {
        // TODO: navigate to BillsPage.fxml
    }

    private void handleTopUp() {
        // TODO: navigate to TopUpPage.fxml
    }

    private void handleViewAllCards() {
        // TODO: navigate to CardsPage.fxml
    }

    private void handleViewHistory() {
        // TODO: navigate to TransactionsHistoryPage.fxml
    }

    private void handleNotifications() {
        // TODO: navigate to NotificationsPage.fxml
    }

    private void setActiveNav(StackPane activeBtn) {
        for (StackPane nav : List.of(navHomeBtn, navHistoryBtn, navCardsBtn, navSettingsBtn)) {
            nav.getStyleClass().remove("nav-icon-btn-active");
            if (!nav.getStyleClass().contains("nav-icon-btn")) {
                nav.getStyleClass().add("nav-icon-btn");
            }
        }
        activeBtn.getStyleClass().remove("nav-icon-btn");
        activeBtn.getStyleClass().add("nav-icon-btn-active");
        // TODO: swap page content per tab once the other dashboard pages exist
    }
}