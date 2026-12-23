import java.util.ArrayList;
import java.util.List;

public class KidsWithGreatestCandies {

    public List<Boolean> kidsWithCandies(int[] candies, int extraCandies) {
        int greatest = 0;
        for (int count : candies) {
            greatest = Math.max(greatest, count);
        }

        List<Boolean> result = new ArrayList<>(candies.length);
        for (int count : candies) {
            result.add((long) count + extraCandies >= greatest);
        }
        return result;
    }
}

// Time Complexity: O(n)
// Space Complexity: O(1) auxiliary, excluding output
