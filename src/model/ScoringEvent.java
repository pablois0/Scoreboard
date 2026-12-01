package model;

public class ScoringEvent {

    private final ScoreType scoreType;
    private final Side teamSide;

    public ScoringEvent(ScoreType scoreType, Side teamSide) {
        this.scoreType = scoreType;
        this.teamSide = teamSide;
    }

    public ScoreType getScoreType() {
        return scoreType;
    }

    public Side getTeamSide() {
        return teamSide;
    }
}