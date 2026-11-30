public class SongPairsDivisibleBy60 {

    // Song durations are nonnegative.
    public int numPairsDivisibleBy60(int[] time) {
        int[] frequency = new int[60];
        int pairs = 0;
        for (int duration : time) {
            int remainder = duration % 60;
            int complement = (60 - remainder) % 60;
            // Pair the current song with earlier songs before counting it.
            pairs += frequency[complement];
            frequency[remainder]++;
        }
        return pairs;
    }
}

// Time Complexity: O(n)
// Space Complexity: O(1)
