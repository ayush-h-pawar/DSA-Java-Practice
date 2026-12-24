public class CountSmallerValues {

    // Input values are in the range 0 through 100.
    public int[] smallerNumbersThanCurrent(int[] nums) {
        int[] counts = new int[101];
        for (int value : nums) {
            counts[value]++;
        }

        int smaller = 0;
        for (int value = 0; value < counts.length; value++) {
            int frequency = counts[value];
            counts[value] = smaller;
            smaller += frequency;
        }

        int[] result = new int[nums.length];
        for (int i = 0; i < nums.length; i++) {
            result[i] = counts[nums[i]];
        }
        return result;
    }
}

// Time Complexity: O(n)
// Space Complexity: O(1) auxiliary, excluding output
