package edu.uic.cs342.poker.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.Arrays;
import org.junit.jupiter.api.Test;

public class ThreeCardLogicTest {

    private ArrayList<Card> hand(Card a, Card b, Card c) {
        return new ArrayList<>(Arrays.asList(a, b, c));
    }

    /** Cards with different suits */
    private ArrayList<Card> mixed(int a, int b, int c) {
        return hand(new Card('H', a), new Card('D', b), new Card('S', c));
    }

    /** Suited cards */
    private ArrayList<Card> suited(char suit, int a, int b, int c) {
        return hand(new Card(suit, a), new Card(suit, b), new Card(suit, c));
    }

    // evalHand ranks

    @Test
    void straightFlushIsRank1() {
        assertEquals(1, ThreeCardLogic.evalHand(suited('H', 5, 6, 7)));
    }

    @Test
    void threeOfAKindIsRank2() {
        assertEquals(2, ThreeCardLogic.evalHand(mixed(9, 9, 9)));
    }

    @Test
    void straightIsRank3() {
        assertEquals(3, ThreeCardLogic.evalHand(mixed(5, 6, 7)));
    }

    @Test
    void flushIsRank4() {
        assertEquals(4, ThreeCardLogic.evalHand(suited('H', 2, 7, 11)));
    }

    @Test
    void pairIsRank5() {
        assertEquals(5, ThreeCardLogic.evalHand(mixed(8, 8, 3)));
    }

    @Test
    void highCardIsRank6() {
        assertEquals(6, ThreeCardLogic.evalHand(mixed(2, 7, 11)));
    }

    // evalHand edge cases

    @Test
    void aceLowStraightIsRank3() {
        assertEquals(3, ThreeCardLogic.evalHand(mixed(14, 2, 3)));
    }

    @Test
    void aceLowStraightFlushIsRank1() {
        assertEquals(1, ThreeCardLogic.evalHand(suited('S', 14, 2, 3)));
    }

    @Test
    void queenKingAceIsAStraight() {
        assertEquals(3, ThreeCardLogic.evalHand(mixed(12, 13, 14)));
    }

    @Test
    void kingAceTwoDoesNotWrapAround() {
        // K-A-2 is NOT a straight, so it is just a high card
        assertEquals(6, ThreeCardLogic.evalHand(mixed(13, 14, 2)));
    }

    @Test
    void pairIsFoundNoMatterWhereTheCardsAre() {
        assertEquals(5, ThreeCardLogic.evalHand(mixed(3, 9, 3)));
        assertEquals(5, ThreeCardLogic.evalHand(mixed(9, 3, 3)));
        assertEquals(5, ThreeCardLogic.evalHand(mixed(3, 3, 9)));
    }

    @Test
    void evalHandDoesNotChangeTheHand() {
        ArrayList<Card> h = mixed(13, 2, 7);
        ThreeCardLogic.evalHand(h);
        assertEquals(13, h.get(0).getValue());
        assertEquals(2, h.get(1).getValue());
        assertEquals(7, h.get(2).getValue());
    }

    // evalPPWinnings

    @Test
    void pairPlusStraightFlushPays40To1() {
        assertEquals(400, ThreeCardLogic.evalPPWinnings(suited('H', 5, 6, 7), 10));
    }

    @Test
    void pairPlusThreeOfAKindPays30To1() {
        assertEquals(300, ThreeCardLogic.evalPPWinnings(mixed(9, 9, 9), 10));
    }

    @Test
    void pairPlusStraightPays6To1() {
        assertEquals(60, ThreeCardLogic.evalPPWinnings(mixed(5, 6, 7), 10));
    }

    @Test
    void pairPlusFlushPays3To1() {
        assertEquals(30, ThreeCardLogic.evalPPWinnings(suited('C', 2, 7, 11), 10));
    }

    @Test
    void pairPlusPairPays1To1() {
        assertEquals(10, ThreeCardLogic.evalPPWinnings(mixed(8, 8, 3), 10));
    }

    @Test
    void pairPlusHighCardPaysNothing() {
        assertEquals(0, ThreeCardLogic.evalPPWinnings(mixed(2, 7, 11), 10));
    }

    @Test
    void pairPlusMinimumBetBoundary() {
        assertEquals(5, ThreeCardLogic.evalPPWinnings(mixed(8, 8, 3), 5));
    }

    @Test
    void pairPlusMaximumBetBoundary() {
        assertEquals(1000, ThreeCardLogic.evalPPWinnings(suited('H', 5, 6, 7), 25));
    }

    // compareHands: 1 = dealer wins, 2 = player wins, 0 = tie

    @Test
    void dealerWinsWithHigherRank() {
        // dealer three of a kind vs player pair
        assertEquals(1, ThreeCardLogic.compareHands(mixed(4, 4, 4), mixed(13, 13, 2)));
    }

    @Test
    void playerWinsWithHigherRank() {
        // dealer pair vs player flush
        assertEquals(2, ThreeCardLogic.compareHands(mixed(13, 13, 2), suited('H', 2, 7, 11)));
    }

    @Test
    void straightFlushBeatsThreeOfAKind() {
        assertEquals(1, ThreeCardLogic.compareHands(suited('H', 5, 6, 7), mixed(14, 14, 14)));
    }

    @Test
    void identicalValuesAreATie() {
        assertEquals(0, ThreeCardLogic.compareHands(mixed(13, 9, 4), mixed(13, 9, 4)));
    }

    @Test
    void highCardTieBrokenByLowestCard() {
        assertEquals(2, ThreeCardLogic.compareHands(mixed(13, 9, 4), mixed(13, 9, 5)));
    }

    @Test
    void pairTieBrokenByKicker() {
        assertEquals(2, ThreeCardLogic.compareHands(mixed(8, 8, 3), mixed(8, 8, 5)));
    }

    @Test
    void higherPairBeatsLowerPairEvenWithAWorseKicker() {
        assertEquals(1, ThreeCardLogic.compareHands(mixed(9, 9, 2), mixed(8, 8, 14)));
    }

    @Test
    void higherThreeOfAKindWins() {
        assertEquals(2, ThreeCardLogic.compareHands(mixed(9, 9, 9), mixed(10, 10, 10)));
    }

    @Test
    void higherFlushWins() {
        assertEquals(1, ThreeCardLogic.compareHands(suited('H', 14, 5, 3), suited('D', 13, 12, 10)));
    }

    @Test
    void aceLowStraightIsTheLowestStraight() {
        assertEquals(2, ThreeCardLogic.compareHands(mixed(14, 2, 3), mixed(2, 3, 4)));
    }

    @Test
    void aceHighStraightBeatsAceLowStraight() {
        assertEquals(1, ThreeCardLogic.compareHands(mixed(12, 13, 14), mixed(14, 2, 3)));
    }

    // dealerQualifies
    @Test
    void queenHighQualifies() {
        assertTrue(ThreeCardLogic.dealerQualifies(mixed(12, 7, 3)));
    }

    @Test
    void jackHighDoesNotQualify() {
        assertFalse(ThreeCardLogic.dealerQualifies(mixed(11, 10, 4)));
    }

    @Test
    void anyPairQualifiesEvenWithLowCards() {
        assertTrue(ThreeCardLogic.dealerQualifies(mixed(2, 2, 5)));
    }

    // handName

    @Test
    void handNamesMatchRanks() {
        assertEquals("Straight Flush", ThreeCardLogic.handName(1));
        assertEquals("Three of a Kind", ThreeCardLogic.handName(2));
        assertEquals("Straight", ThreeCardLogic.handName(3));
        assertEquals("Flush", ThreeCardLogic.handName(4));
        assertEquals("Pair", ThreeCardLogic.handName(5));
        assertEquals("High Card", ThreeCardLogic.handName(6));
    }
}