public class SeparateBlackAndWhiteBalls {

    public long minimumSteps(String s) {
        int black = 0;
        long swaps = 0;
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == '1') {
                black++;
            } else {
                // This white ball needs to cross each black ball to its left.
                swaps += black;
            }
        }
        return swaps;
    }
}

// Time Complexity: O(n)
// Space Complexity: O(1)
