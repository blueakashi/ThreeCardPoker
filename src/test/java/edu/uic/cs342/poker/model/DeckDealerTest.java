package edu.uic.cs342.poker.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;
import org.junit.jupiter.api.Test;

public class DeckDealerTest {

    // Turns cards into text and removes duplicates

    private Set<String> cardNames(Iterable<Card> cards) {
        Set<String> names = new HashSet<>();
        for (Card c : cards) {
            names.add(c.toString());
        }
        return names;
    }

    // Deck

    @Test
    void newDeckHas52Cards() {
        Deck deck = new Deck();
        assertEquals(52, deck.size());
    }

    @Test
    void deckHas13CardsOfEachSuit() {
        Deck deck = new Deck();
        for (char suit : new char[]{'C', 'D', 'H', 'S'}) {
            int count = 0;
            for (Card c : deck) {
                if (c.getSuit() == suit) {
                    count++;
                }
            }
            assertEquals(13, count);
        }
    }

    @Test
    void deckHasNoDuplicateCards() {
        Deck deck = new Deck();
        assertEquals(52, cardNames(deck).size());
    }

    @Test
    void deckValuesRunFrom2ToAce() {
        Deck deck = new Deck();
        int min = 100;
        int max = 0;
        for (Card c : deck) {
            min = Math.min(min, c.getValue());
            max = Math.max(max, c.getValue());
        }
        assertEquals(2, min);
        assertEquals(14, max);
    }

    @Test
    void resetRestoresAFullDeck() {
        Deck deck = new Deck();
        for (int i = 0; i < 10; i++) {
            deck.remove(deck.size() - 1);
        }
        assertEquals(42, deck.size());

        deck.reset();
        assertEquals(52, deck.size());
    }

    @Test
    void resettingTwiceDoesNotCreateDuplicates() {
        Deck deck = new Deck();
        deck.reset();
        deck.reset();
        assertEquals(52, deck.size());
        assertEquals(52, cardNames(deck).size());
    }

    @Test
    void shuffleKeepsTheSame52Cards() {
        Deck deck = new Deck();
        Set<String> before = cardNames(deck);
        deck.shuffle();
        assertEquals(52, deck.size());
        assertEquals(before, cardNames(deck));
    }

    @Test
    void shuffleChangesTheOrder() {
        Deck deck = new Deck();
        ArrayList<String> before = new ArrayList<>();
        for (Card c : deck) {
            before.add(c.toString());
        }

        deck.shuffle();
        ArrayList<String> after = new ArrayList<>();
        for (Card c : deck) {
            after.add(c.toString());
        }
        assertNotEquals(before, after);
    }

    // Dealer

    @Test
    void newDealerStartsWith52Cards() {
        Dealer dealer = new Dealer();
        assertEquals(52, dealer.cardsLeft());
    }

    @Test
    void dealHandGivesThreeCards() {
        Dealer dealer = new Dealer();
        assertEquals(3, dealer.dealHand().size());
    }

    @Test
    void dealHandGivesThreeDifferentCards() {
        Dealer dealer = new Dealer();
        assertEquals(3, cardNames(dealer.dealHand()).size());
    }

    @Test
    void dealHandRemovesThreeCardsFromTheDeck() {
        Dealer dealer = new Dealer();
        dealer.dealHand();
        assertEquals(49, dealer.cardsLeft());
    }

    @Test
    void dealtCardsAreValidCards() {
        Dealer dealer = new Dealer();
        for (Card c : dealer.dealHand()) {
            assertTrue(c.getValue() >= 2 && c.getValue() <= 14);
            assertTrue("CDHS".indexOf(c.getSuit()) >= 0);
        }
    }

    @Test
    void differentHandsNeverShareACard() {
        Dealer dealer = new Dealer();
        Set<String> seen = new HashSet<>();
        for (int i = 0; i < 17; i++) {
            for (Card c : dealer.dealHand()) {
                seen.add(c.toString());
            }
        }
        assertEquals(51, seen.size());
        assertEquals(1, dealer.cardsLeft());
    }

    @Test
    void newRoundRestoresAFullDeck() {
        Dealer dealer = new Dealer();
        dealer.dealHand();
        dealer.dealHand();
        assertEquals(46, dealer.cardsLeft());

        dealer.newRound();
        assertEquals(52, dealer.cardsLeft());
    }

    @Test
    void dealerReshufflesWhenFewerThanThreeCardsRemain() {
        Dealer dealer = new Dealer();
        for (int i = 0; i < 17; i++) {
            dealer.dealHand();
        }
        assertEquals(1, dealer.cardsLeft());

        ArrayList<Card> hand = dealer.dealHand();
        assertEquals(3, hand.size());
        assertEquals(49, dealer.cardsLeft());
    }
}