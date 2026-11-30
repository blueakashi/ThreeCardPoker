package edu.uic.cs342.poker;

import edu.uic.cs342.poker.model.Card;
import javafx.scene.control.Label;

public class CardView {

    //Face up card
    public static Label makeCard(Card c) {
        Label label = new Label();
        label.getStyleClass().add("card");
        showFace(label, c);
        return label;
    }

    //Face down card
    public static Label makeCardBack() {
        Label label = new Label("?");
        label.getStyleClass().add("card");
        label.getStyleClass().add("card-back");
        return label;
    }

    public static void showFace(Label label, Card c) {
        label.setText(rankName(c.getValue()) + suitSymbol(c.getSuit()));
        label.getStyleClass().remove("card-back");
        label.getStyleClass().remove("card-red");
        if (c.getSuit() == 'H' || c.getSuit() == 'D') {
            label.getStyleClass().add("card-red");
        }
    }

    private static String rankName(int value) {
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

    private static String suitSymbol(char suit) {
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
}