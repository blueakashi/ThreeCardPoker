package edu.uic.cs342.poker.controller;

import edu.uic.cs342.poker.RulesDialog;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import edu.uic.cs342.poker.Navigator;
import javafx.application.Platform;
import javafx.scene.control.Alert;

public class WelcomeController {
    @FXML
    private void handlePlay() {
        Navigator.startNewGame();
        Navigator.showGame();
    }

    @FXML
    private void handleRules() {
        RulesDialog.show();
    }

    @FXML
    private void handleTheme() {
        Navigator.toggleTheme();
    }

    @FXML
    private void handleExit() {
        Platform.exit();
    }
}