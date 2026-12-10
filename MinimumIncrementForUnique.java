import java.util.Arrays;

public class MinimumIncrementForUnique {

    public int minIncrementForUnique(int[] nums) {
        int[] sorted = nums.clone();
        Arrays.sort(sorted);
        int nextFree = Integer.MIN_VALUE;
        int moves = 0;

        for (int value : sorted) {
            // Assign the smallest unused value that this element can reach.
            int assigned = Math.max(value, nextFree);
            moves += assigned - value;
            nextFree = assigned + 1;
        }
        return moves;
    }
}

// Time Complexity: O(n log n)
// Space Complexity: O(n)
