public class AvailableRookCaptures {

    public int numRookCaptures(char[][] board) {
        for (int row = 0; row < board.length; row++) {
            for (int col = 0; col < board[row].length; col++) {
                if (board[row][col] == 'R') {
                    return countCaptures(board, row, col);
                }
            }
        }
        return 0;
    }

    private int countCaptures(char[][] board, int row, int col) {
        int[][] directions = {{0, 1}, {0, -1}, {1, 0}, {-1, 0}};
        int captures = 0;
        for (int[] direction : directions) {
            int r = row + direction[0];
            int c = col + direction[1];
            while (r >= 0 && r < board.length && c >= 0 && c < board[r].length) {
                char square = board[r][c];
                if (square != '.') {
                    if (square == 'p') {
                        captures++;
                    }
                    break;
                }
                r += direction[0];
                c += direction[1];
            }
        }
        return captures;
    }
}

// Time Complexity: O(rows * columns)
// Space Complexity: O(1)
