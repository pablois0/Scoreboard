package app;

import controller.OperatorController;
import controller.SpectatorController;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import model.Scoreboard;


public class App extends Application {

    @Override
    public void start(Stage spectatorStage) throws Exception {
        Scoreboard scoreboard = new Scoreboard();
        String css = getClass().getResource("/view/styles.css").toExternalForm();

        FXMLLoader spectatorLoader = new FXMLLoader(getClass().getResource("/view/spectator.fxml"));
        Parent spectatorRoot = spectatorLoader.load();
        SpectatorController spectatorController = spectatorLoader.getController();
        spectatorController.setScoreboard(scoreboard);
        scoreboard.addListener(spectatorController);

        FXMLLoader operatorLoader = new FXMLLoader(getClass().getResource("/view/operator.fxml"));
        Parent operatorRoot = operatorLoader.load();
        OperatorController operatorController = operatorLoader.getController();
        operatorController.setScoreboard(scoreboard);
        scoreboard.addListener(operatorController);

        Scene spectatorScene = new Scene(spectatorRoot);
        spectatorScene.getStylesheets().add(css);

        Scene operatorScene = new Scene(operatorRoot);
        operatorScene.getStylesheets().add(css);

        spectatorStage.setTitle("Spectator View");
        spectatorStage.setScene(spectatorScene);
        spectatorStage.show();

        Stage operatorStage = new Stage();
        operatorStage.setTitle("Operator View");
        operatorStage.setScene(operatorScene);
        operatorStage.show();
    }

    /**
     * Starts the JavaFX runtime. JavaFX then calls start to build the window.
     */
    public static void main(String[] args) {
        launch(args);
    }
}
