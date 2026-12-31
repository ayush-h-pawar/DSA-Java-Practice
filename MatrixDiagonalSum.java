public class MatrixDiagonalSum {

    public int diagonalSum(int[][] mat) {
        int sum = 0;
        for (int row = 0; row < mat.length; row++) {
            int opposite = mat.length - 1 - row;
            sum += mat[row][row];
            if (opposite != row) {
                sum += mat[row][opposite];
            }
        }
        return sum;
    }
}

// Time Complexity: O(n)
// Space Complexity: O(1)
