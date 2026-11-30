package edu.uic.cs342.poker.controller;

import edu.uic.cs342.poker.Navigator;
import edu.uic.cs342.poker.RulesDialog;
import edu.uic.cs342.poker.model.Card;
import edu.uic.cs342.poker.model.GameService;
import edu.uic.cs342.poker.model.Player;
import java.util.ArrayList;
import javafx.animation.FadeTransition;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.util.Duration;

public class GameController {

    @FXML private Label statusLabel;
    @FXML private HBox dealerCardBox;

    // Player 1
    @FXML private Label balanceLabel1;
    @FXML private Label winningsLabel1;
    @FXML private Label messageLabel1;
    @FXML private TextField anteField1;
    @FXML private TextField pairPlusField1;
    @FXML private Button submitButton1;
    @FXML private Button playButton1;
    @FXML private Button foldButton1;
    @FXML private HBox cardBox1;

    // Player 2
    @FXML private Label balanceLabel2;
    @FXML private Label winningsLabel2;
    @FXML private Label messageLabel2;
    @FXML private TextField anteField2;
    @FXML private TextField pairPlusField2;
    @FXML private Button submitButton2;
    @FXML private Button playButton2;
    @FXML private Button foldButton2;
    @FXML private HBox cardBox2;

    private final GameService game = Navigator.getGame();

    @FXML
    private void initialize() {
        for (int i = 0; i < 3; i++) {
            dealerCardBox.getChildren().add(makeCardBack());
            cardBox1.getChildren().add(makeSlot());
            cardBox2.getChildren().add(makeSlot());
        }
        setMessage1("");
        setMessage2("");
        statusLabel.setText("Type your wagers!");
        refresh();
        checkOutOfMoney();
    }

    // Player 1 buttons
    @FXML
    private void handleSubmit1() {
        String error = wagerError(1, anteField1.getText(), pairPlusField1.getText());
        if (!error.isEmpty()) {
            setMessage1(error);
            return;
        }
        int ante = Integer.parseInt(anteField1.getText().trim());
        int pairPlus = readPairPlus(pairPlusField1.getText());

        game.submitWagers(1, ante, pairPlus);
        setMessage1("");
        afterSubmit(1);
    }

    @FXML
    private void handlePlay1() {
        game.play(1);
        afterDecision(1, "Play");
    }

    @FXML
    private void handleFold1() {
        game.fold(1);
        afterDecision(1, "Fold");
    }

    // Player 2 buttons
    @FXML
    private void handleSubmit2() {
        String error = wagerError(2, anteField2.getText(), pairPlusField2.getText());
        if (!error.isEmpty()) {
            setMessage2(error);
            return;
        }
        int ante = Integer.parseInt(anteField2.getText().trim());
        int pairPlus = readPairPlus(pairPlusField2.getText());

        game.submitWagers(2, ante, pairPlus);
        setMessage2("");
        afterSubmit(2);
    }

    @FXML
    private void handlePlay2() {
        game.play(2);
        afterDecision(2, "Play");
    }

    @FXML
    private void handleFold2() {
        game.fold(2);
        afterDecision(2, "Fold");
    }

    // Top buttons
    @FXML
    private void handleRules() {
        RulesDialog.show();
    }

    @FXML
    private void handleTheme() {
        Navigator.toggleTheme();
    }

    @FXML
    private void handleReturn() {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION,
                "Leave this game? Your current game and winnings will be lost.",
                ButtonType.YES, ButtonType.NO);
        alert.setHeaderText("Return to the main menu?");
        ButtonType answer = alert.showAndWait().orElse(ButtonType.NO);
        if (answer == ButtonType.YES) {
            Navigator.showWelcome();
        }
    }

    // Checking wagers
    private String wagerError(int playerNumber, String anteText, String pairPlusText) {
        int ante;
        int pairPlus;

        try {
            ante = Integer.parseInt(anteText.trim());
            pairPlus = readPairPlus(pairPlusText);
        } catch (NumberFormatException e) {
            return "Invalid wager!";
        }

        if (!GameService.isValidAnte(ante)) {
            return "Invalid wager! Ante must be $5 - $25.";
        }
        if (!GameService.isValidPairPlus(pairPlus)) {
            return "Invalid wager! Pair Plus must be empty, or $5 - $25.";
        }
        Player p = game.getPlayer(playerNumber);
        if (!GameService.canAfford(p, ante, pairPlus)) {
            return "Not enough balance. Your Play bet must also match your Ante.";
        }
        return "";
    }

    private int readPairPlus(String text) {
        String trimmed = text.trim();
        if (trimmed.isEmpty()) {
            return 0;
        }
        return Integer.parseInt(trimmed);
    }

    private void afterSubmit(int playerNumber) {
        if (game.getPhase() == GameService.DECISION) {
            showAllCards();
            statusLabel.setText("Cards dealt. Play bet or Fold!");
        } else {
            statusLabel.setText("Player " + playerNumber
                    + " is ready. Waiting for the other player...");
        }
        refresh();
    }

    private void afterDecision(int playerNumber, String choice) {
        refresh();
        if (game.getPhase() == GameService.RESULT) {
            Navigator.showResult();
        } else {
            statusLabel.setText("Player " + playerNumber + " chose " + choice
                    + ". Waiting for the other player...");
        }
    }

    // Update screen
    private void refresh() {
        int phase = game.getPhase();
        Player p1 = game.getPlayer(1);
        Player p2 = game.getPlayer(2);

        // Player 1
        balanceLabel1.setText("Balance: $" + p1.getBalance());
        winningsLabel1.setText("Cumulative Winnings: $" + p1.getTotalWinnings());
        boolean canBet1 = phase == GameService.BETTING && !p1.hasSubmittedWagers();
        anteField1.setDisable(!canBet1);
        pairPlusField1.setDisable(!canBet1);
        submitButton1.setDisable(!canBet1);
        boolean canDecide1 = phase == GameService.DECISION && !p1.hasDecided();
        playButton1.setDisable(!canDecide1);
        foldButton1.setDisable(!canDecide1);

        // Player 2
        balanceLabel2.setText("Balance: $" + p2.getBalance());
        winningsLabel2.setText("Cumulative Winnings: $" + p2.getTotalWinnings());
        boolean canBet2 = phase == GameService.BETTING && !p2.hasSubmittedWagers();
        anteField2.setDisable(!canBet2);
        pairPlusField2.setDisable(!canBet2);
        submitButton2.setDisable(!canBet2);
        boolean canDecide2 = phase == GameService.DECISION && !p2.hasDecided();
        playButton2.setDisable(!canDecide2);
        foldButton2.setDisable(!canDecide2);
    }

    private void checkOutOfMoney() {
        int smallestRound = 2 * GameService.MIN_BET;
        int broke = 0;   // 0 means nobody is out of money

        if (game.getPlayer(1).getBalance() < smallestRound) {
            broke = 1;
        } else if (game.getPlayer(2).getBalance() < smallestRound) {
            broke = 2;
        }

        if (broke != 0) {
            statusLabel.setText("Player " + broke
                    + " can't afford a bet. Press Return and start a new game.");
            anteField1.setDisable(true);
            pairPlusField1.setDisable(true);
            submitButton1.setDisable(true);
            anteField2.setDisable(true);
            pairPlusField2.setDisable(true);
            submitButton2.setDisable(true);
        }
    }

    private void setMessage1(String text) {
        boolean hasText = !text.isEmpty();
        messageLabel1.setText(text);
        messageLabel1.setVisible(hasText);
        messageLabel1.setManaged(hasText);   // hidden = takes up no space
    }

    private void setMessage2(String text) {
        boolean hasText = !text.isEmpty();
        messageLabel2.setText(text);
        messageLabel2.setVisible(hasText);
        messageLabel2.setManaged(hasText);
    }

    // ===== Cards =====
    private void showAllCards() {
        showHand(cardBox1, game.getPlayer(1).getHand());
        showHand(cardBox2, game.getPlayer(2).getHand());
    }

    private void showHand(HBox box, ArrayList<Card> hand) {
        box.getChildren().clear();
        for (Card c : hand) {
            Label cardLabel = makeCard(c);
            box.getChildren().add(cardLabel);
            fadeIn(cardLabel);
        }
    }

    private Label makeCard(Card c) {
        Label label = new Label(rankName(c.getValue()) + suitSymbol(c.getSuit()));
        label.getStyleClass().add("card");
        if (c.getSuit() == 'H' || c.getSuit() == 'D') {
            label.getStyleClass().add("card-red");
        }
        return label;
    }

    private Label makeCardBack() {
        Label label = new Label("?");
        label.getStyleClass().add("card");
        label.getStyleClass().add("card-back");
        return label;
    }

    private Label makeSlot() {
        Label label = new Label("");
        label.getStyleClass().add("card-slot");
        return label;
    }

    private String rankName(int value) {
        if (value == 14) {
            return "A";
        } else if (value == 13) {
            return "K";
        } else if (value == 12) {
            return "Q";
        } else if (value == 11) {
            return "J";
        } else {
            return String.valueOf(value);
        }
    }

    private String suitSymbol(char suit) {
        if (suit == 'H') {
            return "♥";
        } else if (suit == 'D') {
            return "♦";
        } else if (suit == 'C') {
            return "♣";
        } else {
            return "♠";
        }
    }

    // Fade in animation
    private void fadeIn(Label card) {
        FadeTransition fade = new FadeTransition(Duration.millis(600), card);
        fade.setFromValue(0);   // start invisible
        fade.setToValue(1);     // end fully visible
        fade.play();
    }
}
