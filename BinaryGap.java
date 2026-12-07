public class BinaryGap {

    public int binaryGap(int n) {
        int previous = -1;
        int best = 0;

        for (int position = 0; n != 0; position++, n >>>= 1) {
            if ((n & 1) != 0) {
                if (previous >= 0) {
                    best = Math.max(best, position - previous);
                }
                previous = position;
            }
        }
        return best;
    }
}

// Time Complexity: O(log n) for positive n
// Space Complexity: O(1)
