public class ReplaceElementsWithGreatestOnRight {

    public int[] replaceElements(int[] arr) {
        int[] result = new int[arr.length];
        if (arr.length == 0) {
            return result;
        }

        int last = arr.length - 1;
        int greatest = arr[last];
        result[last] = -1;
        for (int i = last - 1; i >= 0; i--) {
            result[i] = greatest;
            greatest = Math.max(greatest, arr[i]);
        }
        return result;
    }
}

// Time Complexity: O(n)
// Space Complexity: O(1) auxiliary, excluding the output array
