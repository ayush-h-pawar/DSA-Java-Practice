public class MostCompetitiveSubsequence {

    // A competitive subsequence is lexicographically smallest among those of length k.
    public int[] mostCompetitive(int[] nums, int k) {
        int[] result = new int[k];
        int size = 0;

        for (int i = 0; i < nums.length; i++) {
            int remaining = nums.length - i;
            // Remove a larger suffix element only if the result can still reach k.
            while (size > 0 && size - 1 + remaining >= k && result[size - 1] > nums[i]) {
                size--;
            }
            if (size < k) {
                result[size++] = nums[i];
            }
        }
        return result;
    }
}

// Time Complexity: O(n)
// Space Complexity: O(k), including the result
