public class LargestDigitSumGroups {

    public int countLargestGroup(int n) {
        int maxDigitSum = 9 * Integer.toString(n).length();
        int[] groups = new int[maxDigitSum + 1];
        int largestSize = 0;
        int largestGroups = 0;

        for (long value = 1; value <= n; value++) {
            int sum = 0;
            for (long digits = value; digits > 0; digits /= 10) {
                sum += (int) (digits % 10);
            }
            int size = ++groups[sum];
            if (size > largestSize) {
                largestSize = size;
                largestGroups = 1;
            } else if (size == largestSize) {
                largestGroups++;
            }
        }
        return largestGroups;
    }
}

// Time Complexity: O(n log(n + 1))
// Space Complexity: O(log(n + 1))
