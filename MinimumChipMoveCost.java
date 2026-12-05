public class MinimumChipMoveCost {

    public int minCostToMoveChips(int[] position) {
        int odd = 0;
        for (int index : position) {
            odd += index & 1;
        }

        // Moves of two are free, so only chips crossing parity incur a cost.
        return Math.min(odd, position.length - odd);
    }
}

// Time Complexity: O(n)
// Space Complexity: O(1)
