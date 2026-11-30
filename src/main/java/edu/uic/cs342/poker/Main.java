package edu.uic.cs342.poker;

import javafx.application.Application;
import javafx.stage.Stage;

public class Main extends Application {
    @Override
    public void start(Stage stage) {
        stage.setTitle("Three Card Poker");
        Navigator.setStage(stage);
        Navigator.showWelcome();
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
