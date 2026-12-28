public class WeeklySavingsTotal {

    public int totalMoney(int n) {
        long weeks = n / 7;
        long days = n % 7;
        // Week w starts at w + 1 and adds seven consecutive deposits.
        long completeWeeks = 28 * weeks + 7 * weeks * (weeks - 1) / 2;
        long remainingDays = days * (weeks + 1) + days * (days - 1) / 2;
        return (int) (completeWeeks + remainingDays);
    }
}

// Time Complexity: O(1)
// Space Complexity: O(1)
