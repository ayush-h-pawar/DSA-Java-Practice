public class StepsToReduceNumberToZero {

    // The input is nonnegative.
    public int numberOfSteps(int num) {
        int steps = 0;
        while (num > 0) {
            if ((num & 1) == 0) {
                num /= 2;
            } else {
                num--;
            }
            steps++;
        }
        return steps;
    }
}

// Time Complexity: O(log(num + 2))
// Space Complexity: O(1)
