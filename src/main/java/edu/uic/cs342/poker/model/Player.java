package edu.uic.cs342.poker.model;

import java.util.ArrayList;

public class Player {
    public static final int STARTING_BALANCE = 100;

    private ArrayList<Card> hand = new ArrayList<>();
    private int anteBet;
    private int pairPlusBet;
    private int playBet;
    private int totalWinnings;
    private int balance =  STARTING_BALANCE;
    private boolean folded;
    private boolean wagersSubmitted;
    private boolean decided;
    private int roundNet;
    private String outcomeText = "";

    public ArrayList<Card> getHand() {
        return hand;
    }

    public void setHand(ArrayList<Card> hand) {
        this.hand = hand;
    }

    public int getAnteBet() {
        return anteBet;
    }

    public void setAnteBet(int anteBet) {
        this.anteBet = anteBet;
    }

    public int getPairPlusBet() {
        return pairPlusBet;
    }

    public void setPairPlusBet(int pairPlusBet) {
        this.pairPlusBet = pairPlusBet;
    }

    public int getPlayBet() {
        return playBet;
    }

    public void setPlayBet(int playBet) {
        this.playBet = playBet;
    }

    public int getTotalWinnings() {
        return totalWinnings;
    }

    public void addWinnings(int amount) {
        totalWinnings += amount;
        balance += amount;
    }

    public int getBalance() {
        return balance;
    }

    public boolean hasFolded() {
        return folded;
    }

    public void setFolded(boolean folded) {
        this.folded = folded;
    }

    public boolean hasSubmittedWagers() {
        return wagersSubmitted;
    }

    public void setWagersSubmitted(boolean wagersSubmitted) {
        this.wagersSubmitted = wagersSubmitted;
    }

    public boolean hasDecided() {
        return decided;
    }

    public void setDecided(boolean decided) {
        this.decided = decided;
    }

    public int getRoundNet() {
        return roundNet;
    }

    public void setRoundNet(int roundNet) {
        this.roundNet = roundNet;
    }

    public String getOutcomeText() {
        return outcomeText;
    }

    public void setOutcomeText(String outcomeText) {
        this.outcomeText = outcomeText;
    }

    public void resetForNewRound() {
        hand = new ArrayList<>();
        anteBet = 0;
        pairPlusBet = 0;
        playBet = 0;
        folded = false;
        wagersSubmitted = false;
        decided = false;
        roundNet = 0;
        outcomeText = "";
    }
}
