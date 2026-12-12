public class ThirdDistinctMaximum {

    // The input contains at least one element.
    public int thirdMax(int[] nums) {
        long first = Long.MIN_VALUE;
        long second = Long.MIN_VALUE;
        long third = Long.MIN_VALUE;

        for (int value : nums) {
            if (value == first || value == second || value == third) {
                continue;
            }
            if (value > first) {
                third = second;
                second = first;
                first = value;
            } else if (value > second) {
                third = second;
                second = value;
            } else if (value > third) {
                third = value;
            }
        }
        return (int) (third == Long.MIN_VALUE ? first : third);
    }
}

// Time Complexity: O(n)
// Space Complexity: O(1)
