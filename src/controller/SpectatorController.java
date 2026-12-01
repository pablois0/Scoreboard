package controller;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import model.Scoreboard;
import model.ScoreboardListener;

public class SpectatorController implements ScoreboardListener {
    @FXML private Label homeTeamName;
    @FXML private Label visitorTeamName;
    @FXML private Label homeTeamScore;
    @FXML private Label visitingTeamScore;

    private Scoreboard scoreboard;

    public void setScoreboard(Scoreboard scoreboard) {
        this.scoreboard = scoreboard;
        onScoreboardChanged(); // Update the UI with the initial state of the scoreboard
    }

    @Override
    public void onScoreboardChanged() {
        if (scoreboard.getHomeTeamName() == null || scoreboard.getAwayTeamName() == null) {
            homeTeamName.setText("Home");
            visitorTeamName.setText("Visiting");
        } else {
            homeTeamName.setText(scoreboard.getHomeTeamName());
            visitorTeamName.setText(scoreboard.getAwayTeamName());
        }
        homeTeamScore.setText(String.valueOf(scoreboard.getHomeScore()));
        visitingTeamScore.setText(String.valueOf(scoreboard.getAwayScore()));
    }
}
