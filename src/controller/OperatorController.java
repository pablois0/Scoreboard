package controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.control.Button;
import javafx.scene.control.RadioButton;
import javafx.scene.control.ToggleGroup;
import model.Scoreboard;
import model.ScoreboardListener;


public class OperatorController implements ScoreboardListener {
    @FXML private TextField homeTeamName;
    @FXML private TextField visitingTeamName;
    @FXML private Label statusLabel;
    @FXML private Label lastActionLabel;
    @FXML private ToggleGroup selectGroupScore;
    @FXML private RadioButton homeButton;
    @FXML private RadioButton visitorButton;
    @FXML private Label homeScoreLabel;
    @FXML private Label visitingScoreLabel;


    private Scoreboard scoreboard;

    public void setScoreboard(Scoreboard scoreboard) {
        this.scoreboard = scoreboard;
        onScoreboardChanged(); // Update the UI with the initial state of the scoreboard
    }

    @FXML
    private void setUpdateNames(ActionEvent event) {
        String homeName = homeTeamName.getText().trim();
        String awayName = visitingTeamName.getText().trim();
        try {
            scoreboard.setTeamNames(homeName, awayName);
            statusLabel.setText("Team names set successfully.");
        } catch (IllegalArgumentException e) {
            statusLabel.setText("Error: " + e.getMessage());
        }
    }

    @FXML
    private void add6ToScore(ActionEvent event) {
        addPoints(6);
    }

    @FXML
    private void add3ToScore(ActionEvent event) {
        addPoints(3);
    }

    @FXML
    private void add2ToScore(ActionEvent event) {
        addPoints(2);
    }

    @FXML
    private void add1ToScore(ActionEvent event) {
        addPoints(1);
    }

    private void addPoints(int points) {
        RadioButton selectedButton = (RadioButton) selectGroupScore.getSelectedToggle();
        if (selectedButton == null) {
            statusLabel.setText("Error: Please select a team to add points.");
            return;
        }

        try {
            if (selectedButton == homeButton) {
                scoreboard.addPointsToHome(points);
            } else if (selectedButton == visitorButton) {
                scoreboard.addPointsToAway(points);
            }
            statusLabel.setText("Added " + points + " points to " + selectedButton.getText() + ".");
        } catch (IllegalStateException | IllegalArgumentException e) {
            statusLabel.setText("Error: " + e.getMessage());
        }
    }

    @FXML
    private void undoLastAction(ActionEvent event) {
        //check history first
        if(scoreboard.canUndo()) {
            scoreboard.undoLast();
            statusLabel.setText("Last action undone.");
        } else {
            statusLabel.setText("Error: No actions to undo.");
        }
    }

    @FXML
    private void clearGame(ActionEvent event) {
        scoreboard.clearGame();
        statusLabel.setText("Game cleared.");
    }

    @Override
    public void onScoreboardChanged() {
        // Need the label to contain the name and the score. Example: Aggies the Great: 6
        if(scoreboard.getHomeTeamName() == null || scoreboard.getAwayTeamName() == null) {
            homeScoreLabel.setText("Home Team: " + scoreboard.getHomeScore());
            visitingScoreLabel.setText("Visiting Team: " + scoreboard.getAwayScore());
        } else {
            homeScoreLabel.setText(scoreboard.getHomeTeamName() + ": " + scoreboard.getHomeScore());
            visitingScoreLabel.setText(scoreboard.getAwayTeamName() + ": " + scoreboard.getAwayScore());
        }
        lastActionLabel.setText(scoreboard.getLastActionDescription());
    }
}
