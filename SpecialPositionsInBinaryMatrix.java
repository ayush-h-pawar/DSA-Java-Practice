public class SpecialPositionsInBinaryMatrix {

    public int numSpecial(int[][] mat) {
        int[] rows = new int[mat.length];
        int[] columns = new int[mat[0].length];
        for (int row = 0; row < rows.length; row++) {
            for (int column = 0; column < columns.length; column++) {
                rows[row] += mat[row][column];
                columns[column] += mat[row][column];
            }
        }

        int special = 0;
        for (int row = 0; row < rows.length; row++) {
            if (rows[row] == 1) {
                for (int column = 0; column < columns.length; column++) {
                    if (mat[row][column] == 1 && columns[column] == 1) {
                        special++;
                    }
                }
            }
        }
        return special;
    }
}

// Time Complexity: O(rows * columns)
// Space Complexity: O(rows + columns)
