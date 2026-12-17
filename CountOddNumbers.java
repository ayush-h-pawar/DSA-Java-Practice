public class CountOddNumbers {

    // The bounds are nonnegative and low <= high.
    public int countOdds(int low, int high) {
        return (int) (((long) high + 1) / 2 - low / 2);
    }
}

// Time Complexity: O(1)
// Space Complexity: O(1)
