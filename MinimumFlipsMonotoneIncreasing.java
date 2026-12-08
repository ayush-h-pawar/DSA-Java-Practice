public class MinimumFlipsMonotoneIncreasing {

    public int minFlipsMonoIncr(String s) {
        int ones = 0;
        int flips = 0;

        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == '1') {
                ones++;
            } else {
                // Flip this zero to one, or flip all earlier ones to zero.
                flips = Math.min(flips + 1, ones);
            }
        }
        return flips;
    }
}

// Time Complexity: O(n)
// Space Complexity: O(1)
