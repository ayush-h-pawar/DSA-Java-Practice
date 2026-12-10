public class PrefixAlignedFlips {

    // Flips is a permutation of the one-based bit positions.
    public int numTimesAllBlue(int[] flips) {
        int rightmost = 0;
        int aligned = 0;
        for (int i = 0; i < flips.length; i++) {
            rightmost = Math.max(rightmost, flips[i]);
            // Exactly i + 1 distinct bits are set at this point.
            if (rightmost == i + 1) {
                aligned++;
            }
        }
        return aligned;
    }
}

// Time Complexity: O(n)
// Space Complexity: O(1)
