package model;
import java.util.Deque;
import java.util.List;

public class Scoreboard {
    private int homeScore;
    private int awayScore;
    private String homeTeamName;
    private String awayTeamName;
    private List<ScoreboardListener> listeners = new java.util.ArrayList<>();
    private Deque<ScoringEvent> scoringEvents = new java.util.ArrayDeque<>();

    public void addListener(ScoreboardListener listener){
        listeners.add(listener);
    }

    public Scoreboard() {
        this.homeScore = 0;
        this.awayScore = 0;
        this.homeTeamName = null;
        this.awayTeamName = null;
    }

    public void setTeamNames(String home, String away){
        // Set the team names, blank or null team names are rejected using IllegalArgumentException
        if (home == null || home.isBlank() || away == null || away.isBlank()) {
            throw new IllegalArgumentException("Team names cannot be null or blank");
        }
        this.homeTeamName = home.trim();
        this.awayTeamName = away.trim();
        notifyListeners();
    }

    public String getHomeTeamName(){
        return homeTeamName;
    }

    public String getAwayTeamName(){
        return awayTeamName;
    }

    public int getHomeScore(){
        return homeScore;
    }

    public int getAwayScore(){
        return awayScore;
    }

    public void addPointsToHome(int points){
        if (homeTeamName == null || homeTeamName.isBlank()) {
            throw new IllegalStateException("Home team name is not set");
        }
        scoringEvents.addLast(new ScoringEvent(ScoreType.fromNumericValue(points), Side.HOME));
        homeScore += points;
        notifyListeners();
    }

    public void addPointsToAway(int points){
        if (awayTeamName == null || awayTeamName.isBlank()) {
            throw new IllegalStateException("Away team name is not set");
        }
        scoringEvents.addLast(new ScoringEvent(ScoreType.fromNumericValue(points), Side.AWAY));
        awayScore += points;
        notifyListeners();
    }

    public boolean canUndo(){
        return !scoringEvents.isEmpty();
    }

    public void undoLast(){
        if (!scoringEvents.isEmpty()) {
            ScoringEvent event = scoringEvents.removeLast();
            if (event.getTeamSide() == Side.HOME) {
                homeScore -= event.getScoreType().getPoints();
            } else {
                awayScore -= event.getScoreType().getPoints();
            }
            notifyListeners();
        }
    }

    public void clearGame(){
        homeScore = 0;
        awayScore = 0;
        scoringEvents.clear();
        notifyListeners();
    }

    private void notifyListeners() {
        for (ScoreboardListener listener : listeners) {
            listener.onScoreboardChanged();
        }
    }

    public String getLastActionDescription() {
        if (scoringEvents.isEmpty()) {
            return "No actions yet.";
        }
        ScoringEvent lastEvent = scoringEvents.peekLast();
        if(lastEvent.getTeamSide() == Side.HOME) {
            return getHomeTeamName() + " +" + lastEvent.getScoreType().getPoints() + " (" + lastEvent.getScoreType().getLabel() + ")";
        } else {
            return getAwayTeamName() + " +" + lastEvent.getScoreType().getPoints() + " (" + lastEvent.getScoreType().getLabel() + ")";
        }
    }
}
