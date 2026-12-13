public class LuckyIntegerInArray {

    public int findLucky(int[] arr) {
        int[] counts = new int[arr.length + 1];
        for (int value : arr) {
            // A candidate cannot occur more times than there are elements.
            if (value > 0 && value <= arr.length) {
                counts[value]++;
            }
        }
        for (int value = arr.length; value > 0; value--) {
            if (counts[value] == value) {
                return value;
            }
        }
        return -1;
    }
}

// Time Complexity: O(n)
// Space Complexity: O(n)
