package edu.uic.cs342.poker.model;

import java.util.ArrayList;
import java.util.Arrays;

public class ThreeCardLogic {
    private static int[] valuesDescending(ArrayList<Card> hand) {
        int[] values = {hand.get(0).getValue(), hand.get(1).getValue(), hand.get(2).getValue()};
        Arrays.sort(values);

        return new int[]{values[2], values[1], values[0]};
    }

    private static boolean isStraight(int[] v) {
        boolean normalStraight = v[0] - 1 == v[1] && v[1] - 1 == v[2];
        boolean aceStraight = v[0] == 14 && v[1] == 3 && v[2] == 2;

        return normalStraight || aceStraight;
    }

    public static int evalHand(ArrayList<Card> hand) {
        int[] v = valuesDescending(hand);

        boolean flush = hand.get(0).getSuit() == hand.get(1).getSuit() &&
                hand.get(1).getSuit() == hand.get(2).getSuit();
        boolean straight = isStraight(v);

        if (straight && flush) return 1; //Straight flush
        if (v[0] == v[1] && v[1] == v[2]) return 2; //Three of a kind
        if (straight) return 3; //Straight
        if (flush) return 4; //Flush
        if (v[0] == v[1] || v[1] == v[2]) return 5; //Pair
        return 6; //High card
    }

    public static int evalPPWinnings(ArrayList<Card> hand, int bet) {
        switch (evalHand(hand)) {
            case 1: return bet * 40;
            case 2: return bet * 30;
            case 3: return bet * 6;
            case 4: return bet * 3;
            case 5: return bet * 1;
            default: return 0;
        }
    }

    private static int[] tiebreakValues(ArrayList<Card> hand) {
        int[] v = valuesDescending(hand);
        int rank = evalHand(hand);
        if ((rank == 1 || rank == 3) && v[0] == 14 && v[1] == 3) {
            return new int[]{3, 2, 1};
        }
        if (rank == 5) {
            int pair = (v[0] == v[1]) ? v[0] : v[1];
            int kicker = (v[0] == v[1]) ? v[2] : v[0];
            return new int[]{pair, pair, kicker};
        }
        return v;
    }

    public static int compareHands(ArrayList<Card> dealer, ArrayList<Card> player) {
        int dealerRank = evalHand(dealer);
        int playerRank = evalHand(player);

        if (dealerRank < playerRank) return 1; //Dealer wins
        if (playerRank < dealerRank) return 2; //Player wins

        int[] dealerTie = tiebreakValues(dealer);
        int[] playerTie = tiebreakValues(player);
        for (int i = 0; i < dealerTie.length; i++) {
            if (dealerTie[i] > playerTie[i]) return 1;
            if (dealerTie[i] < playerTie[i]) return 2;
        }
        return 0; //Tie
    }

    public static boolean dealerQualifies(ArrayList<Card> dealer) {
        if (evalHand(dealer) != 6) {
            return true;
        }

        return valuesDescending(dealer)[0] >= 12;
    }

    public static String handName(int rank) {
        switch (rank) {
            case 1: return "Straight Flush";
            case 2: return "Three of a Kind";
            case 3: return "Straight";
            case 4: return "Flush";
            case 5: return "Pair";
            default: return "High Card";
        }
    }
}
