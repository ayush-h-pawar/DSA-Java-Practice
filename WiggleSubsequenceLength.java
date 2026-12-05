public class WiggleSubsequenceLength {

    public int wiggleMaxLength(int[] nums) {
        if (nums.length == 0) {
            return 0;
        }

        int length = 1;
        int lastDirection = 0;
        for (int i = 1; i < nums.length; i++) {
            int direction = Integer.compare(nums[i], nums[i - 1]);
            // A run in the same direction contributes just one turning point.
            if (direction != 0 && direction != lastDirection) {
                length++;
                lastDirection = direction;
            }
        }
        return length;
    }
}

// Time Complexity: O(n)
// Space Complexity: O(1)
