public class ShortestRemovalForSortedArray {

    public int findLengthOfShortestSubarray(int[] arr) {
        int prefixEnd = 0;
        while (prefixEnd + 1 < arr.length && arr[prefixEnd] <= arr[prefixEnd + 1]) {
            prefixEnd++;
        }
        if (prefixEnd + 1 >= arr.length) {
            return 0;
        }

        int suffixStart = arr.length - 1;
        while (suffixStart > prefixEnd && arr[suffixStart - 1] <= arr[suffixStart]) {
            suffixStart--;
        }

        int shortest = Math.min(arr.length - prefixEnd - 1, suffixStart);
        int right = suffixStart;
        for (int left = 0; left <= prefixEnd; left++) {
            // Both runs are sorted, so later prefix values cannot join an earlier suffix.
            while (right < arr.length && arr[right] < arr[left]) {
                right++;
            }
            shortest = Math.min(shortest, right - left - 1);
        }
        return shortest;
    }
}

// Time Complexity: O(n)
// Space Complexity: O(1)
