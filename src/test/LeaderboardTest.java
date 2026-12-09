package test;

import model.MatchRecord;
import model.Player;
import service.Leaderboard;
import service.PlayerRegistry;

// Tests Leaderboard sorting (insertion sort), tie-breaks, the empty case,
// and that PlayerRegistry returns the same player for a repeated name.
public class LeaderboardTest {
    public static void main(String[] args) {
        PlayerRegistry registry = new PlayerRegistry();
        Leaderboard leaderboard = new Leaderboard(registry);

        // Empty leaderboard
        System.out.println("Empty leaderboard (expect 'No players yet'):");
        leaderboard.display();

        Player amy = registry.getOrCreate("Amy");
        Player ben = registry.getOrCreate("Ben");
        Player cal = registry.getOrCreate("Cal");
        Player dan = registry.getOrCreate("Dan");

        // Amy: 3 wins from 3 → 100% (win = own score lower)
        amy.recordMatch(new MatchRecord("X", 5, 20));
        amy.recordMatch(new MatchRecord("X", 5, 20));
        amy.recordMatch(new MatchRecord("X", 5, 20));

        // Ben: 1 win, 1 loss → 50%
        ben.recordMatch(new MatchRecord("X", 5, 20));   // win
        ben.recordMatch(new MatchRecord("X", 20, 5));   // loss

        // Cal: 1 win, 2 losses → 33.3% (ties Ben on wins, lower win % → below Ben)
        cal.recordMatch(new MatchRecord("X", 5, 20));   // win
        cal.recordMatch(new MatchRecord("X", 20, 5));   // loss
        cal.recordMatch(new MatchRecord("X", 20, 5));   // loss

        // Dan: no matches → 0 wins, 0.0% (checks the divide-by-zero guard)

        System.out.println("\nExpected order: Amy (3), Ben (1, 50%), Cal (1, 33.3%), Dan (0)");
        leaderboard.display();

        // Case-insensitive lookup returns the SAME player, so history carries forward
        System.out.println("\ngetOrCreate(\"amy\") is Amy (expect true): " + (registry.getOrCreate("amy") == amy));
        System.out.println("Registry size still 4 (expect 4): " + registry.size());
        System.out.println("findPlayer(\"Nobody\") is null (expect true): " + (registry.findPlayer("Nobody") == null));
    }
}