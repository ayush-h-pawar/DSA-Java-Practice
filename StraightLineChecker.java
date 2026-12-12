public class StraightLineChecker {

    // The input contains at least two distinct coordinate pairs.
    public boolean checkStraightLine(int[][] coordinates) {
        long dx = (long) coordinates[1][0] - coordinates[0][0];
        long dy = (long) coordinates[1][1] - coordinates[0][1];
        for (int i = 2; i < coordinates.length; i++) {
            long x = (long) coordinates[i][0] - coordinates[0][0];
            long y = (long) coordinates[i][1] - coordinates[0][1];
            // Cross multiplication also handles vertical lines.
            if (dx * y != dy * x) {
                return false;
            }
        }
        return true;
    }
}

// Time Complexity: O(n)
// Space Complexity: O(1)
