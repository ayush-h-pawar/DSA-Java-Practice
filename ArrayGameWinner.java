public class ArrayGameWinner {

    // The array contains at least two distinct values, and k is positive.
    public int getWinner(int[] arr, int k) {
        int leader = arr[0];
        int wins = 0;

        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > leader) {
                leader = arr[i];
                wins = 0;
            }
            wins++;
            if (wins == k) {
                return leader;
            }
        }

        // Once every challenger has played, the maximum can win indefinitely.
        return leader;
    }
}

// Time Complexity: O(n)
// Space Complexity: O(1)
