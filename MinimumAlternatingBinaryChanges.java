public class MinimumAlternatingBinaryChanges {

    public int minOperations(String s) {
        int changesStartingWithZero = 0;
        for (int i = 0; i < s.length(); i++) {
            char expected = (i % 2 == 0) ? '0' : '1';
            if (s.charAt(i) != expected) {
                changesStartingWithZero++;
            }
        }

        // Every mismatch for one alternating pattern is a match for the other.
        return Math.min(changesStartingWithZero, s.length() - changesStartingWithZero);
    }
}

// Time Complexity: O(n)
// Space Complexity: O(1)
