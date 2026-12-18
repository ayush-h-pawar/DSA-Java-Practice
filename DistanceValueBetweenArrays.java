import java.util.Arrays;

public class DistanceValueBetweenArrays {

    public int findTheDistanceValue(int[] arr1, int[] arr2, int d) {
        int[] sorted = arr2.clone();
        Arrays.sort(sorted);

        int count = 0;
        for (int value : arr1) {
            int index = Arrays.binarySearch(sorted, value);
            if (index >= 0) {
                continue;
            }
            int next = -index - 1;
            // Only the two neighbors of the insertion point can be closest.
            boolean closeOnLeft = next > 0 && (long) value - sorted[next - 1] <= d;
            boolean closeOnRight = next < sorted.length && (long) sorted[next] - value <= d;
            if (!closeOnLeft && !closeOnRight) {
                count++;
            }
        }
        return count;
    }
}

// Time Complexity: O((n + m) log(m + 2)), where n and m are the array lengths
// Space Complexity: O(m)
