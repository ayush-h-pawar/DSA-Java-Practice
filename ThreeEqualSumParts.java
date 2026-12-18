public class ThreeEqualSumParts {

    public boolean canThreePartsEqualSum(int[] arr) {
        long total = 0;
        for (int value : arr) {
            total += value;
        }
        if (arr.length < 3 || total % 3 != 0) {
            return false;
        }

        long target = total / 3;
        long sum = 0;
        int completed = 0;
        // Reserve the last element for the final nonempty part.
        for (int i = 0; i < arr.length - 1; i++) {
            sum += arr[i];
            if (sum == target) {
                completed++;
                if (completed == 2) {
                    return true;
                }
                sum = 0;
            }
        }
        return false;
    }
}

// Time Complexity: O(n)
// Space Complexity: O(1)
