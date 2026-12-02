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
        check(g, "description after away 2pt", s.getLastActionDescription().equals("Texas Longhorns +2 (Two-Point Conversion)"));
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
    }

    public static void main(String[] args) {
        testInitialState();
        testTeamNames();
        testScoring();
        testUndo();
        testClearGame();
        System.out.println();
        System.out.println("Passed: " + passed + "  Failed: " + failed);
    }
}
