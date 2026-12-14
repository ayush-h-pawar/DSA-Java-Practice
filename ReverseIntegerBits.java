public class ReverseIntegerBits {

    public int reverseBits(int n) {
        int reversed = 0;
        // Process all 32 positions, including leading zeros.
        for (int i = 0; i < Integer.SIZE; i++) {
            reversed = (reversed << 1) | (n & 1);
            n >>>= 1;
        }
        return reversed;
    }
}

// Time Complexity: O(1)
// Space Complexity: O(1)
