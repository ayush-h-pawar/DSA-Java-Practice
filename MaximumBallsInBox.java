public class MaximumBallsInBox {

    public int countBalls(int lowLimit, int highLimit) {
        int[] counts = new int[9 * Integer.toString(highLimit).length() + 1];
        int largest = 0;
        for (long ball = lowLimit; ball <= highLimit; ball++) {
            int digitSum = 0;
            for (long digits = ball; digits > 0; digits /= 10) {
                digitSum += (int) (digits % 10);
            }
            largest = Math.max(largest, ++counts[digitSum]);
        }
        return largest;
    }
}

// Time Complexity: O(n * d), where n is the interval size and d is the maximum digit count
// Space Complexity: O(d)
