import java.util.Arrays;
import java.util.Comparator;

public class SortIntegersByBitCount {

    public int[] sortByBits(int[] arr) {
        Integer[] values = new Integer[arr.length];
        for (int i = 0; i < arr.length; i++) {
            values[i] = arr[i];
        }
        Arrays.sort(values, Comparator.comparingInt((Integer value) -> Integer.bitCount(value))
                .thenComparingInt(Integer::intValue));

        int[] sorted = new int[arr.length];
        for (int i = 0; i < arr.length; i++) {
            sorted[i] = values[i];
        }
        return sorted;
    }
}

// Time Complexity: O(n log n)
// Space Complexity: O(n)
