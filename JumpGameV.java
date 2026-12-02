import java.util.Arrays;
import java.util.Comparator;

public class JumpGameV {

    public int maxJumps(int[] arr, int d) {
        Integer[] byHeight = new Integer[arr.length];
        for (int i = 0; i < arr.length; i++) {
            byHeight[i] = i;
        }
        Arrays.sort(byHeight, Comparator.comparingInt(index -> arr[index]));

        int[] reachable = new int[arr.length];
        int maximum = 0;
        for (int index : byHeight) {
            int best = 1;
            for (int next = index - 1; next >= 0 && index - next <= d; next--) {
                if (arr[next] >= arr[index]) {
                    break;
                }
                best = Math.max(best, 1 + reachable[next]);
            }
            for (int next = index + 1; next < arr.length && next - index <= d; next++) {
                if (arr[next] >= arr[index]) {
                    break;
                }
                best = Math.max(best, 1 + reachable[next]);
            }

            // Every valid landing position is lower and has already been evaluated.
            reachable[index] = best;
            maximum = Math.max(maximum, best);
        }
        return maximum;
    }
}

// Time Complexity: O(n log(n + 1) + n * min(d, n))
// Space Complexity: O(n)
