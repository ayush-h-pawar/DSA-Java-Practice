public class MaximumTruckUnits {

    public int maximumUnits(int[][] boxTypes, int truckSize) {
        int[][] sorted = boxTypes.clone();
        java.util.Arrays.sort(sorted, (a, b) -> Integer.compare(b[1], a[1]));

        int total = 0;
        for (int[] type : sorted) {
            int loaded = Math.min(truckSize, type[0]);
            total += loaded * type[1];
            truckSize -= loaded;
            if (truckSize == 0) {
                break;
            }
        }
        return total;
    }
}

// Time Complexity: O(n log n)
// Space Complexity: O(n)
