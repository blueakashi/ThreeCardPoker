# Three Card Poker
![Casino background](docs/casino.png)

A desktop card game where two players are against a the dealer in **Three Card Poker.** Players can bet wagers and choose to play or fold.

---

## Table of Contents

1. [Features](#features)
3. [Overview](#overview)
4. [How the Game Works](#how-the-game-works)
5. [Visuals and Demos](#visuals-and-demos)
6. [Installation and Usage](#installation-and-usage)
7. [Project Structure](#project-structure)

---

## Features

- **Two players vs. the dealer** on one screen, taking turns at the same computer
- **Ante and optional Pair Plus bets** ($5 - $25 each), with a $100 starting balance per player
- **Play or Fold** after seeing your three cards
- **Full hand ranking and tie-breaking**
- **Three screens:** Welcome, Game, and Results
- **Card animations** 
- **Built-in rules dialog**
- **Light and night themes**
- **50+ automated unit tests**

---
## Overview

Three Card Poker is a faster version of poker. Each player gets only three cards after they place an initial bet. Players bet against the dealer instead of against each other. This app lets two people sit at one computer, place their bets, look at their cards, and decide whether to play or fold. The dealer then reveals their hand, and the game decides who wins and calculates winnings.


---

## How the Game Works

1. Each player places an **Ante** ($5-$25) and an optional **Pair Plus** ($5-$25).
2. Everyone then gets 3 cards and chooses to **Play** (same amount as Ante) or **Fold**.
3. **Fold** = you quit and lose your Ante and Pair Plus.
4. The dealer needs **Queen-high or better** to qualify. If not, Ante and Play are returned.
5. If the dealer qualifies, the better hand wins your Ante and Play.
6. **Pair Plus** pays on your own hand

**Hand rankings (best to worst):** Straight Flush > Three of a Kind > Straight > Flush > Pair > High Card

| Pair Plus Hand | Payout |
|----------------|--------|
| Straight Flush | 40 : 1 |
| Three of a Kind | 30 : 1 |
| Straight | 6 : 1 |
| Flush | 3 : 1 |
| Pair | 1 : 1 |

---

## Visuals and Demos

**Welcome screen**
![Welcome screen](docs/welcome.png)

**Game screen**
![Game screen](docs/game.png)

**Results screen**
![Results screen](docs/result.png)

**Video walkthrough**

Video link: https://docs.google.com/videos/d/1PI8ArG-T16yNRm7nhx-LOUJsBcA2fbyS65dRjOx1oj0/play?usp=sharing

---

## Usage

### Requirements

- **JDK 25** or newer
- **Apache Maven** 3.9+

### Run the game

```bash
mvn clean javafx:run
```

### Run the tests

```bash
mvn test
```

### How to play

1. Click **Start** on the Welcome screen.
2. Each player enters an Ante (and optionally a Pair Plus) and submits.
3. Once both players have bet, cards are dealt. Each player clicks **Play** or **Fold**.
4. View the Results screen, then play again or return to the Welcome screen.

---

## Project Structure

```
src/
├── main/
│   ├── java/edu/uic/cs342/poker/
│   │   ├── Main.java              # Starts the app
│   │   ├── Navigator.java         # Loads screens and switches themes
│   │   ├── CardView.java          # Draws a card
│   │   ├── RulesDialog.java       # Rules pop-up
│   │   ├── controller/            # Welcome, Game, and Result screen controllers
│   │   └── model/                 # Card, Deck, Dealer, Player, GameService, ThreeCardLogic
│   └── resources/edu/uic/cs342/poker/
│       ├── fxml/                  # Screen layouts
│       └── css/                   # Light and night themes
└── test/java/edu/uic/cs342/poker/model/
    ├── ThreeCardLogicTest.java
    └── DeckDealerTest.java
```
