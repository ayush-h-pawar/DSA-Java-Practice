public class EvenDigitSumCount {

    public int countEven(int num) {
        int count = 0;
        for (int value = 1; value <= num; value++) {
            int sum = 0;
            for (int digits = value; digits > 0; digits /= 10) {
                sum += digits % 10;
            }
            if (sum % 2 == 0) {
                count++;
            }
        }
        return count;
    }
}

// Time Complexity: O(num log(num + 1))
// Space Complexity: O(1)
