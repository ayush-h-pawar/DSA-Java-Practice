public class InterleaveArrayHalves {

    // nums contains two halves of length n.
    public int[] shuffle(int[] nums, int n) {
        int[] result = new int[nums.length];
        for (int i = 0; i < n; i++) {
            result[2 * i] = nums[i];
            result[2 * i + 1] = nums[n + i];
        }
        return result;
    }
}

// Time Complexity: O(n)
// Space Complexity: O(1) auxiliary, excluding output
