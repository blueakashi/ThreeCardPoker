package edu.uic.cs342.poker;

import edu.uic.cs342.poker.model.GameService;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Navigator {

    private static Stage stage;
    private static GameService game = new GameService();
    private static final String BASE_CSS = "/edu/uic/cs342/poker/css/style.css";
    private static final String NIGHT_CSS = "/edu/uic/cs342/poker/css/style-night.css";
    private static boolean nightTheme = false;

    public static void setStage(Stage window) {
        stage = window;
    }

    public static GameService getGame() {
        return game;
    }

    public static void startNewGame() {
        game = new GameService();
    }

    public static void showWelcome() {
        show("welcome.fxml");
    }

    public static void showGame() {
        show("game.fxml");
    }

    public static void showResult() {
        show("result.fxml");
    }

    public static void toggleTheme() {
        nightTheme = !nightTheme;
        if (stage.getScene() != null) {
            applyTheme(stage.getScene());
        }
    }

    private static void applyTheme(Scene scene) {
        scene.getStylesheets().clear();
        scene.getStylesheets().add(Navigator.class.getResource(BASE_CSS).toExternalForm());
        if (nightTheme) {
            scene.getStylesheets().add(Navigator.class.getResource(NIGHT_CSS).toExternalForm());
        }
    }

    private static void show(String fxmlName) {
        try {
            FXMLLoader loader = new FXMLLoader(
                    Navigator.class.getResource("/edu/uic/cs342/poker/fxml/" + fxmlName));
            Parent root = loader.load();

            if (stage.getScene() == null) {
                Scene scene = new Scene(root, 1000, 720);
                applyTheme(scene);
                stage.setScene(scene);
            } else {
                stage.getScene().setRoot(root);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
