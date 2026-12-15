public class SetMismatchFinder {

    // Values are in 1..n, with one duplicate and one missing value.
    public int[] findErrorNums(int[] nums) {
        boolean[] seen = new boolean[nums.length + 1];
        int duplicate = 0;
        long difference = 0;
        for (int i = 0; i < nums.length; i++) {
            int value = nums[i];
            if (seen[value]) {
                duplicate = value;
            }
            seen[value] = true;
            difference += (i + 1) - value;
        }

        // The expected sum minus the actual sum is missing minus duplicate.
        return new int[]{duplicate, (int) (duplicate + difference)};
    }
}

// Time Complexity: O(n)
// Space Complexity: O(n)
