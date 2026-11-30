package edu.uic.cs342.poker.model;

import java.util.ArrayList;

public class Dealer {
    private final Deck deck = new Deck();

    public ArrayList<Card> dealHand() {
        if (deck.size() < 3) {
            deck.reset();
        }

        ArrayList<Card> hand = new ArrayList<>();
        for (int i = 0; i < 3; i++) {
            hand.add(deck.remove(deck.size() - 1));
        }
        return hand;
    }

    public void newRound() {
        deck.reset();
    }

    public int cardsLeft() {
        return deck.size();
    }
}

