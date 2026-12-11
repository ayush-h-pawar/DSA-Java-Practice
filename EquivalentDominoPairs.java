public class EquivalentDominoPairs {

    // Values on each half of a domino are in the range 1 to 9.
    public int numEquivDominoPairs(int[][] dominoes) {
        int[][] seen = new int[10][10];
        int pairs = 0;
        for (int[] domino : dominoes) {
            int low = Math.min(domino[0], domino[1]);
            int high = Math.max(domino[0], domino[1]);
            pairs += seen[low][high]++;
        }
        return pairs;
    }
}

// Time Complexity: O(n)
// Space Complexity: O(1)
