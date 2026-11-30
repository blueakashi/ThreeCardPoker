package edu.uic.cs342.poker;

import javafx.scene.control.Alert;

public class RulesDialog {

    public static void show() {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Rules");
        alert.setHeaderText("How to play Three Card Poker");
        alert.setContentText(
                "1. Each player places an Ante ($5-$25) and an optional Pair Plus ($5-$25).\n"
                        + "2. Everyone then gets 3 cards and chooses to Play (same amount as Ante) or Fold. \n"
                        + "3. Fold = you quit and lose your Ante and Pair Plus.\n"
                        + "4. The dealer needs Queen-high or better to qualify. If not, Ante and Play are returned.\n"
                        + "5. If the dealer qualifies, the better hand wins your Ante and Play.\n"
                        + "6. Pair Plus pays on your own hand: Pair 1:1, Flush 3:1, Straight 6:1, "
                        + "Three of a Kind 30:1, Straight Flush 40:1.\n\n"
                        + "Hand order: Straight Flush > Three of a Kind > Straight > Flush > Pair > High Card.");
        alert.showAndWait();
    }
}