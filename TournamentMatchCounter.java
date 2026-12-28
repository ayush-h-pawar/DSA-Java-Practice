public class TournamentMatchCounter {

    // A tournament starts with at least one team.
    public int numberOfMatches(int n) {
        // Each match eliminates one team, leaving one champion.
        return n - 1;
    }
}

// Time Complexity: O(1)
// Space Complexity: O(1)
