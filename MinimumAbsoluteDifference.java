import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class MinimumAbsoluteDifference {

    public List<List<Integer>> minimumAbsDifference(int[] arr) {
        int[] sorted = arr.clone();
        Arrays.sort(sorted);
        List<List<Integer>> pairs = new ArrayList<>();
        long minimum = Long.MAX_VALUE;
        // In sorted order, a minimum-gap pair occurs between adjacent values.
        for (int i = 1; i < sorted.length; i++) {
            long gap = (long) sorted[i] - sorted[i - 1];
            if (gap < minimum) {
                minimum = gap;
                pairs.clear();
            }
            if (gap == minimum) {
                pairs.add(List.of(sorted[i - 1], sorted[i]));
            }
        }
        return pairs;
    }
}

// Time Complexity: O(n log n)
// Space Complexity: O(n)
