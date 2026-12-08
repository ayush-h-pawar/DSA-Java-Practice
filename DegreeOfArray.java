import java.util.HashMap;
import java.util.Map;

public class DegreeOfArray {

    private static class Occurrences {
        final int firstIndex;
        int count;

        Occurrences(int firstIndex) {
            this.firstIndex = firstIndex;
        }
    }

    public int findShortestSubArray(int[] nums) {
        Map<Integer, Occurrences> byValue = new HashMap<>();
        int degree = 0;
        int best = 0;

        for (int i = 0; i < nums.length; i++) {
            Occurrences occurrences = byValue.get(nums[i]);
            if (occurrences == null) {
                occurrences = new Occurrences(i);
                byValue.put(nums[i], occurrences);
            }

            int count = ++occurrences.count;
            int span = i - occurrences.firstIndex + 1;
            if (count > degree) {
                degree = count;
                best = span;
            } else if (count == degree) {
                best = Math.min(best, span);
            }
        }
        return best;
    }
}

// Time Complexity: O(n) expected
// Space Complexity: O(d), where d is the number of distinct values
