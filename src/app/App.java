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

        spectatorStage.setTitle("Spectator View");
        spectatorStage.setScene(new Scene(spectatorRoot));
        spectatorStage.setMinWidth(600);
        spectatorStage.setMinHeight(400);
        spectatorStage.show();

        Stage operatorStage = new Stage();
        operatorStage.setTitle("Operator View");
        operatorStage.setScene(new Scene(operatorRoot));
        operatorStage.setMinWidth(600);
        operatorStage.setMinHeight(400);
        operatorStage.show();
    }

    /**
     * Starts the JavaFX runtime. JavaFX then calls start to build the window.
     */
    public static void main(String[] args) {
        launch(args);
    }
}
