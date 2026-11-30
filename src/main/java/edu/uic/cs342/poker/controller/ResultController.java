package edu.uic.cs342.poker.controller;

import edu.uic.cs342.poker.CardView;
import edu.uic.cs342.poker.Navigator;
import edu.uic.cs342.poker.RulesDialog;
import edu.uic.cs342.poker.model.Card;
import edu.uic.cs342.poker.model.GameService;
import edu.uic.cs342.poker.model.Player;
import edu.uic.cs342.poker.model.ThreeCardLogic;
import java.util.ArrayList;
import javafx.animation.FadeTransition;
import javafx.animation.ScaleTransition;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.util.Duration;

public class ResultController {

    // Dealer area
    @FXML private HBox dealerCardBox;
    @FXML private Label dealerInfoLabel;

    // Player 1
    @FXML private HBox cardBox1;
    @FXML private Label handLabel1;
    @FXML private Label outcomeLabel1;
    @FXML private Label netLabel1;
    @FXML private Label balanceLabel1;
    @FXML private Label winningsLabel1;

    // Player 2
    @FXML private HBox cardBox2;
    @FXML private Label handLabel2;
    @FXML private Label outcomeLabel2;
    @FXML private Label netLabel2;
    @FXML private Label balanceLabel2;
    @FXML private Label winningsLabel2;

    private final GameService game = Navigator.getGame();

    private static final double REVEAL_DELAY = 1600;

    @FXML
    private void initialize() {
        showDealer();
        showPlayer1();
        showPlayer2();
    }

    // Buttons
    @FXML
    private void handlePlayAgain() {
        game.startNextRound();
        Navigator.showGame();
    }

    @FXML
    private void handleReturn() {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION,
                "Return to the main menu? Your winnings for this game will be lost.",
                ButtonType.YES, ButtonType.NO);
        alert.setHeaderText("Leave this game?");
        ButtonType answer = alert.showAndWait().orElse(ButtonType.NO);
        if (answer == ButtonType.YES) {
            Navigator.showWelcome();
        }
    }

    @FXML
    private void handleRules() {
        RulesDialog.show();
    }

    @FXML
    private void handleTheme() {
        Navigator.toggleTheme();
    }

    private void showDealer() {
        ArrayList<Card> hand = game.getDealerHand();

        for (int i = 0; i < hand.size(); i++) {
            Label back = CardView.makeCardBack();
            dealerCardBox.getChildren().add(back);
            flipCard(back, hand.get(i), 300 + i * 400);
        }

        String name = ThreeCardLogic.handName(ThreeCardLogic.evalHand(hand));
        if (game.isDealerQualified()) {
            dealerInfoLabel.setText("Dealer has " + name + " and qualifies.");
        } else {
            dealerInfoLabel.setText("Dealer has " + name
                    + " and does NOT qualify (needs Queen-high).");
        }
        revealLater(dealerInfoLabel);
    }

    private void showPlayer1() {
        Player p = game.getPlayer(1);
        showHand(cardBox1, p.getHand());
        handLabel1.setText(handText(p));
        outcomeLabel1.setText(p.getOutcomeText());
        netLabel1.setText(netText(p.getRoundNet()));
        balanceLabel1.setText("Balance: $" + p.getBalance());
        winningsLabel1.setText("Cumulative Winnings: $" + p.getTotalWinnings());

        revealLater(outcomeLabel1);
        emphasize(netLabel1);
    }

    private void showPlayer2() {
        Player p = game.getPlayer(2);
        showHand(cardBox2, p.getHand());
        handLabel2.setText(handText(p));
        outcomeLabel2.setText(p.getOutcomeText());
        netLabel2.setText(netText(p.getRoundNet()));
        balanceLabel2.setText("Balance: $" + p.getBalance());
        winningsLabel2.setText("Cumulative Winnings: $" + p.getTotalWinnings());

        revealLater(outcomeLabel2);
        emphasize(netLabel2);
    }

    private void showHand(HBox box, ArrayList<Card> hand) {
        for (Card c : hand) {
            box.getChildren().add(CardView.makeCard(c));
        }
    }

    private String handText(Player p) {
        String name = ThreeCardLogic.handName(ThreeCardLogic.evalHand(p.getHand()));
        if (p.hasFolded()) {
            return "Folded (had " + name + ")";
        }
        return "Hand: " + name;
    }

    private String netText(int net) {
        if (net > 0) {
            return "Round result: Won $" + net;
        } else if (net < 0) {
            return "Round result: Lost $" + (-net);
        } else {
            return "Round result: $0 (even)";
        }
    }

    private void flipCard(Label label, Card c, double delayMillis) {
        ScaleTransition close = new ScaleTransition(Duration.millis(200), label);
        close.setFromX(1);
        close.setToX(0);
        close.setDelay(Duration.millis(delayMillis));

        close.setOnFinished(event -> {
            CardView.showFace(label, c);
            ScaleTransition open = new ScaleTransition(Duration.millis(200), label);
            open.setFromX(0);
            open.setToX(1);
            open.play();
        });
        close.play();
    }

    private void revealLater(Node node) {
        node.setOpacity(0);
        FadeTransition fade = new FadeTransition(Duration.millis(500), node);
        fade.setFromValue(0);
        fade.setToValue(1);
        fade.setDelay(Duration.millis(REVEAL_DELAY));
        fade.play();
    }

    private void emphasize(Label label) {
        revealLater(label);

        ScaleTransition pulse = new ScaleTransition(Duration.millis(250), label);
        pulse.setFromX(1);
        pulse.setFromY(1);
        pulse.setToX(1.25);
        pulse.setToY(1.25);
        pulse.setCycleCount(2);
        pulse.setAutoReverse(true);
        pulse.setDelay(Duration.millis(REVEAL_DELAY));
        pulse.play();
    }

}