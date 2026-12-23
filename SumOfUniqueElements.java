public class SumOfUniqueElements {

    // Each value is between 1 and 100.
    public int sumOfUnique(int[] nums) {
        int[] counts = new int[101];
        for (int value : nums) {
            counts[value]++;
        }

        int sum = 0;
        for (int value = 1; value < counts.length; value++) {
            if (counts[value] == 1) {
                sum += value;
            }
        }
        return sum;
    }
}

// Time Complexity: O(n)
// Space Complexity: O(1)
