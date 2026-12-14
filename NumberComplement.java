public class NumberComplement {

    // The input is a nonnegative integer.
    public int findComplement(int num) {
        if (num == 0) {
            return 1;
        }

        int highestBit = Integer.highestOneBit(num);
        // Set all mask bits from the highest set bit down to the least significant bit.
        int mask = highestBit | (highestBit - 1);
        return num ^ mask;
    }
}

// Time Complexity: O(1)
// Space Complexity: O(1)
