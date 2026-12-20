public class HeightChecker {

    // Each height is between 1 and 100.
    public int heightChecker(int[] heights) {
        int[] counts = new int[101];
        for (int height : heights) {
            counts[height]++;
        }

        int mismatches = 0;
        int expected = 1;
        for (int actual : heights) {
            while (counts[expected] == 0) {
                expected++;
            }
            if (actual != expected) {
                mismatches++;
            }
            counts[expected]--;
        }
        return mismatches;
    }
}

// Time Complexity: O(n)
// Space Complexity: O(1)
