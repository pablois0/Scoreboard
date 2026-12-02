package model;

public class ScoreboardTests {
    private static int passed = 0;
    private static int failed = 0;

    private static void check(String group, String name, boolean condition) {
        if (condition) {
            passed++;
            System.out.println("PASS [" + group + "] " + name);
        } else {
            failed++;
            System.out.println("FAIL [" + group + "] " + name);
        }
    }

    private static boolean throwsException(Runnable action, Class<? extends Exception> expected) {
        try {
            action.run();
            return false;
        } catch (Exception e) {
            return expected.isInstance(e);
        }
    }

    private static Scoreboard newGame() {
        Scoreboard scoreboard = new Scoreboard();
        scoreboard.setTeamNames("Aggies", "Texas Longhorns");
        return scoreboard;
    }

    static void testInitialState() {
        String g = "InitialState";
        Scoreboard s = new Scoreboard();
        check(g, "home score starts at 0", s.getHomeScore() == 0);
        check(g, "away score starts at 0", s.getAwayScore() == 0);
        check(g, "home name starts null", s.getHomeTeamName() == null);
        check(g, "away name starts null", s.getAwayTeamName() == null);
        check(g, "no actions yet", s.getLastActionDescription().equals("No actions yet."));
        check(g, "scoring before names set throws", throwsException(() -> s.addPointsToHome(6), IllegalStateException.class));
    }

    static void testTeamNames() {
        String g = "TeamNames";
        Scoreboard s = newGame();
        check(g, "home name set", "Aggies".equals(s.getHomeTeamName()));
        check(g, "away name set", "Texas Longhorns".equals(s.getAwayTeamName()));
        check(g, "blank names rejected", throwsException(() -> s.setTeamNames("", ""), IllegalArgumentException.class));
        check(g, "blank names rejected", throwsException(() -> s.setTeamNames("Aggies", ""), IllegalArgumentException.class));
        check(g, "blank names rejected", throwsException(() -> s.setTeamNames("   ", ""), IllegalArgumentException.class));
        check(g, "null name rejected", throwsException(() -> s.setTeamNames(null, "X"), IllegalArgumentException.class));
        check(g, "names unchanged after rejection", "Aggies".equals(s.getHomeTeamName()));
    }

    static void testScoring() {
        String g = "Scoring";
        Scoreboard s = newGame();
        s.addPointsToHome(6);
        check(g, "home +6", s.getHomeScore() == 6);
        check(g, "description after home TD", s.getLastActionDescription().equals("Aggies +6 (Touchdown)"));
        s.addPointsToAway(3);
        check(g, "away +3", s.getAwayScore() == 3);
        check(g, "description after away FG", s.getLastActionDescription().equals("Texas Longhorns +3 (Field Goal)"));
        s.addPointsToAway(2);
        check(g, "away +2", s.getAwayScore() == 5);
        check(g, "description after away 2pt", s.getLastActionDescription().equals("Texas Longhorns +2 (Two Point Conversion)"));
        s.addPointsToHome(1);
        check(g, "home extra point", s.getHomeScore() == 7);
        check(g, "invalid points (5) throws", throwsException(() -> s.addPointsToHome(5), IllegalArgumentException.class));
        check(g, "score unchanged after invalid points", s.getHomeScore() == 7);
    }

    static void testUndo() {
        String g = "Undo";
        Scoreboard s = newGame();
        s.addPointsToAway(3);
        s.addPointsToHome(1);
        s.undoLast();
        check(g, "undo removes home +1", s.getHomeScore() == 0);
        check(g, "away score kept", s.getAwayScore() == 3);
        check(g, "description back to previous event", s.getLastActionDescription().equals("Texas Longhorns +3 (Field Goal)"));
        s.undoLast();
        check(g, "undo all leaves no actions", s.getLastActionDescription().equals("No actions yet."));
        check(g, "undo on empty does not throw", !throwsException(s::undoLast, Exception.class));
    }

    static void testClearGame() {
        String g = "ClearGame";
        Scoreboard s = newGame();
        s.addPointsToHome(6);
        s.addPointsToAway(3);
        s.clearGame();
        check(g, "home score reset", s.getHomeScore() == 0);
        check(g, "away score reset", s.getAwayScore() == 0);
        check(g, "history cleared", s.getLastActionDescription().equals("No actions yet."));
        check(g, "undo after clear does not throw", !throwsException(s::undoLast, Exception.class));
        check(g, "team names kept", "Aggies".equals(s.getHomeTeamName()) && "Texas Longhorns".equals(s.getAwayTeamName()));
        s.undoLast();
        check(g, "scores still 0 after clear then undo", s.getHomeScore() == 0 && s.getAwayScore() == 0);
    }

    static void testEachPointValue() {
        String g = "EachPointValue";
        for (int p : new int[] {1, 2, 3, 6}) {
            Scoreboard s = newGame();
            s.addPointsToHome(p);
            check(g, "home +" + p + " alone", s.getHomeScore() == p && s.getAwayScore() == 0);
        }
    }

    static void testRenameKeepsScores() {
        String g = "Rename";
        Scoreboard s = newGame();
        s.addPointsToHome(6);
        s.addPointsToAway(3);
        s.setTeamNames("Bears", "Owls");
        check(g, "scores kept after rename", s.getHomeScore() == 6 && s.getAwayScore() == 3);
        check(g, "new names applied", "Bears".equals(s.getHomeTeamName()) && "Owls".equals(s.getAwayTeamName()));
    }

    static void testInvalidPoints() {
        String g = "InvalidPoints";
        Scoreboard s = newGame();
        for (int p : new int[] {0, -6, 4}) {
            check(g, "home " + p + " throws", throwsException(() -> s.addPointsToHome(p), IllegalArgumentException.class));
        }
        check(g, "away 4 throws", throwsException(() -> s.addPointsToAway(4), IllegalArgumentException.class));
        check(g, "scores unchanged", s.getHomeScore() == 0 && s.getAwayScore() == 0);
        check(g, "no event recorded", !s.canUndo());
    }

    static void testInvalidNamesKeepBoth() {
        String g = "InvalidNames";
        Scoreboard s = newGame();
        check(g, "\" \" rejected", throwsException(() -> s.setTeamNames(" ", " "), IllegalArgumentException.class));
        check(g, "valid + invalid rejected", throwsException(() -> s.setTeamNames("Bears", " "), IllegalArgumentException.class));
        check(g, "both names unchanged", "Aggies".equals(s.getHomeTeamName()) && "Texas Longhorns".equals(s.getAwayTeamName()));
    }

    static void testCanUndo() {
        String g = "CanUndo";
        Scoreboard s = newGame();
        check(g, "false at start", !s.canUndo());
        s.addPointsToHome(6);
        check(g, "true after score", s.canUndo());
        s.clearGame();
        check(g, "false after clear", !s.canUndo());
    }

    public static void main(String[] args) {
        testInitialState();
        testTeamNames();
        testScoring();
        testUndo();
        testClearGame();
        testEachPointValue();
        testRenameKeepsScores();
        testInvalidPoints();
        testInvalidNamesKeepBoth();
        testCanUndo();
        System.out.println();
        System.out.println("Passed: " + passed + "  Failed: " + failed);
    }
}
