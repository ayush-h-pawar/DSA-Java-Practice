public class MaximumProductOfTwoElements {

    // The array contains at least two positive integers.
    public int maxProduct(int[] nums) {
        int largest = 0;
        int second = 0;
        for (int value : nums) {
            if (value >= largest) {
                second = largest;
                largest = value;
            } else if (value > second) {
                second = value;
            }
        }
        return (largest - 1) * (second - 1);
    }
}

// Time Complexity: O(n)
// Space Complexity: O(1)
