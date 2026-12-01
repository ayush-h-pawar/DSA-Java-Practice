import java.util.ArrayDeque;
import java.util.Queue;

public class FarthestWaterFromLand {

    private static final int[][] DIRECTIONS = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};

    public int maxDistance(int[][] grid) {
        int rows = grid.length;
        int columns = grid[0].length;
        boolean[][] visited = new boolean[rows][columns];
        Queue<int[]> frontier = new ArrayDeque<>();

        // All land cells start at distance zero.
        for (int row = 0; row < rows; row++) {
            for (int column = 0; column < columns; column++) {
                if (grid[row][column] == 1) {
                    frontier.add(new int[]{row, column});
                    visited[row][column] = true;
                }
            }
        }
        if (frontier.isEmpty() || frontier.size() == rows * columns) {
            return -1;
        }

        int distance = -1;
        while (!frontier.isEmpty()) {
            int levelSize = frontier.size();
            distance++;
            for (int i = 0; i < levelSize; i++) {
                int[] cell = frontier.remove();
                for (int[] direction : DIRECTIONS) {
                    int row = cell[0] + direction[0];
                    int column = cell[1] + direction[1];
                    if (row >= 0 && row < rows && column >= 0 && column < columns
                            && !visited[row][column]) {
                        visited[row][column] = true;
                        frontier.add(new int[]{row, column});
                    }
                }
            }
        }
        return distance;
    }
}

// Time Complexity: O(rows * columns)
// Space Complexity: O(rows * columns)
