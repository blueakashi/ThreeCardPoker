package edu.uic.cs342.poker.model;

import java.util.ArrayList;
import java.util.Collections;

public class Deck extends ArrayList<Card> {
    private static final char[] suits = {'C', 'D', 'H', 'S'};

    public Deck() {
        reset();
    }

    public void reset() {
        clear();
        for (char suit : suits) {
            for (int value = 2; value <= 14; value++) {
                add(new Card(suit, value));
            }
        }
        shuffle();
    }

    public void shuffle() {
        Collections.shuffle(this);
    }
}
