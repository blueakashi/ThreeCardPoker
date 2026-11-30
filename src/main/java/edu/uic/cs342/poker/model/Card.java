package edu.uic.cs342.poker.model;

public class Card {
    private final char suit;
    private final int value;

    public Card(char suit, int value) {
        this.suit = suit;
        this.value = value;
    }

    public char getSuit() {
        return suit;
    }

    public int getValue() {
        return value;
    }

    @Override
    public String toString() {
        return value + "" + suit;
    }
}
