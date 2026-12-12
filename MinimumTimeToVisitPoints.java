public class MinimumTimeToVisitPoints {

    public int minTimeToVisitAllPoints(int[][] points) {
        int time = 0;
        for (int i = 1; i < points.length; i++) {
            int horizontal = Math.abs(points[i][0] - points[i - 1][0]);
            int vertical = Math.abs(points[i][1] - points[i - 1][1]);
            // Diagonal steps cover both axes until the shorter distance is exhausted.
            time += Math.max(horizontal, vertical);
        }
        return time;
    }
}

// Time Complexity: O(n)
// Space Complexity: O(1)
