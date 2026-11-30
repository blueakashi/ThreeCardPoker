package edu.uic.cs342.poker.model;

import java.util.ArrayList;

public class GameService {
    public static final int BETTING = 1;
    public static final int DECISION = 2;
    public static final int RESULT = 3;

    public static final int MIN_BET = 5;
    public static final int MAX_BET = 25;

    private final Dealer dealer = new Dealer();
    private final Player player1 = new Player();
    private final Player player2 = new Player();

    private ArrayList<Card> dealerHand = new ArrayList<>();
    private int phase = BETTING;
    private boolean dealerQualified;

    public Player getPlayer(int number) {
        if (number == 1) {
            return player1;
        }
        return player2;
    }

    public boolean startNextRound() {
        if (phase != RESULT) {
            return false;
        }
        dealer.newRound();
        dealerHand = new ArrayList<>();
        dealerQualified = false;
        player1.resetForNewRound();
        player2.resetForNewRound();
        phase = BETTING;
        return true;
    }

    public static boolean isValidAnte(int amount) {
        return amount >= MIN_BET && amount <= MAX_BET;
    }

    public static boolean isValidPairPlus(int amount) {
        return amount == 0 || (amount >= MIN_BET && amount <= MAX_BET);
    }

    public static boolean canAfford(Player p, int ante, int pairPlus) {
        return 2 * ante + pairPlus <= p.getBalance();
    }

    public boolean submitWagers(int number, int ante, int pairPlus) {
        Player p = getPlayer(number);

        if (phase != BETTING || p.hasSubmittedWagers()) {
            return false;
        }
        if (!isValidAnte(ante) || !isValidPairPlus(pairPlus)) {
            return false;
        }
        if (!canAfford(p, ante, pairPlus)) {
            return false;
        }

        p.setAnteBet(ante);
        p.setPairPlusBet(pairPlus);
        p.setWagersSubmitted(true);

        if (player1.hasSubmittedWagers() && player2.hasSubmittedWagers()) {
            dealCards();
        }
        return true;
    }

    private void dealCards() {
        player1.setHand(dealer.dealHand());
        player2.setHand(dealer.dealHand());
        dealerHand = dealer.dealHand();
        phase = DECISION;
    }

    public boolean play(int number) {
        Player p = getPlayer(number);

        if (phase != DECISION || p.hasDecided()) {
            return false;
        }
        p.setPlayBet(p.getAnteBet());
        p.setDecided(true);
        checkRoundComplete();
        return true;
    }

    public boolean fold(int number) {
        Player p = getPlayer(number);

        if (phase != DECISION || p.hasDecided()) {
            return false;
        }
        p.setFolded(true);
        p.setDecided(true);
        checkRoundComplete();
        return true;
    }

    private void checkRoundComplete() {
        if (player1.hasDecided() && player2.hasDecided()) {
            resolveRound();
        }
    }

    private void resolveRound() {
        dealerQualified = ThreeCardLogic.dealerQualifies(dealerHand);
        resolvePlayer(player1);
        resolvePlayer(player2);
        phase = RESULT;
    }

    private void resolvePlayer(Player p) {
        int net = 0;
        String text;

        if (p.hasFolded()) {
            net = -(p.getAnteBet() + p.getPairPlusBet());
            text = "Folded. Ante and Pair Plus lost.";
        } else if (!dealerQualified) {
            text = "Dealer does not qualify. Ante and Play returned.";
        } else {
            int result = ThreeCardLogic.compareHands(dealerHand, p.getHand());
            if (result == 2) {
                net = p.getAnteBet() + p.getPlayBet();
                text = "Beat the dealer!";
            } else if (result == 1) {
                net = -(p.getAnteBet() + p.getPlayBet());
                text = "Dealer wins.";
            } else {
                text = "Tie with the dealer. Ante and Play returned.";
            }
        }

        if (!p.hasFolded() && p.getPairPlusBet() > 0) {
            int ppWin = ThreeCardLogic.evalPPWinnings(p.getHand(), p.getPairPlusBet());
            if (ppWin > 0) {
                net += ppWin;
                text += " Pair Plus won $" + ppWin + ".";
            } else {
                net -= p.getPairPlusBet();
                text += " Pair Plus lost.";
            }
        }

        p.addWinnings(net);
        p.setRoundNet(net);
        p.setOutcomeText(text);
    }

    public ArrayList<Card> getDealerHand() {
        return dealerHand;
    }

    public int getPhase() {
        return phase;
    }

    public boolean isDealerQualified() {
        return dealerQualified;
    }
}

