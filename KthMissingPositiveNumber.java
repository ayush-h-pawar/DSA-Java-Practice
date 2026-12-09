public class KthMissingPositiveNumber {

    // The array is strictly increasing and contains only positive integers.
    public int findKthPositive(int[] arr, int k) {
        int low = 0;
        int high = arr.length;
        while (low < high) {
            int mid = low + (high - low) / 2;
            int missing = arr[mid] - (mid + 1);
            if (missing < k) {
                low = mid + 1;
            } else {
                high = mid;
            }
        }

        // Exactly low array elements come before the kth missing number.
        return k + low;
    }
}

// Time Complexity: O(log(n + 1))
// Space Complexity: O(1)
