public class MinimumPositiveStartValue {

    public int minStartValue(int[] nums) {
        int prefix = 0;
        int minimum = 0;
        for (int value : nums) {
            prefix += value;
            minimum = Math.min(minimum, prefix);
        }
        return 1 - minimum;
    }
}

// Time Complexity: O(n)
// Space Complexity: O(1)
