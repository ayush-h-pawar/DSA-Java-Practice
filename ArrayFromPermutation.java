public class ArrayFromPermutation {

    // nums is a permutation of the zero-based indices.
    public int[] buildArray(int[] nums) {
        int[] result = new int[nums.length];
        for (int i = 0; i < nums.length; i++) {
            result[i] = nums[nums[i]];
        }
        return result;
    }
}

// Time Complexity: O(n)
// Space Complexity: O(1) auxiliary, excluding output
