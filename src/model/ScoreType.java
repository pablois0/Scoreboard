package model;

public enum ScoreType {
    TOUCHDOWN(6, "Touchdown"),
    FIELD_GOAL(3, "Field Goal"),
    EXTRA_POINT(1, "Extra Point"),
    TWO_POINT_CONVERSION(2, "Two Point Conversion");

    private final int points;
    private final String label;

    ScoreType(int points, String label) {
        this.points = points;
        this.label = label;
    }

    public int getPoints() {
        return points;
    }

    public String getLabel() {
        return label;
    }

    public static ScoreType fromNumericValue(int value) {
        for (ScoreType scoreType : ScoreType.values()) {
            if (scoreType.getPoints() == value) {
                return scoreType;
            }
        }
        throw new IllegalArgumentException("No ScoreType with points: " + value);
    }
}


