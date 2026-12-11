public class CountNegativesInSortedMatrix {

    // Rows and columns are sorted in nonincreasing order.
    public int countNegatives(int[][] grid) {
        if (grid.length == 0) {
            return 0;
        }

        int row = grid.length - 1;
        int column = 0;
        int negatives = 0;
        while (row >= 0 && column < grid[0].length) {
            if (grid[row][column] < 0) {
                // Everything to the right in this row is negative.
                negatives += grid[0].length - column;
                row--;
            } else {
                // Everything above in this column is nonnegative.
                column++;
            }
        }
        return negatives;
    }
}

// Time Complexity: O(rows + columns)
// Space Complexity: O(1)
